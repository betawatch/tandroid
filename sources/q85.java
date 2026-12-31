// default package

import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q85 {
    public final CountDownLatch a = new CountDownLatch(1);
    public volatile boolean b;
    public String c;
    public String d;
    public LaunchActivity e;
    public boolean f;
    public int g;
    public CancellationSignal h;
    public AlertDialog i;

    public final void a() {
        if (this.f || !f()) {
            return;
        }
        this.f = true;
        e();
        try {
            KeyguardManager keyguardManager = (KeyguardManager) this.e.getSystemService("keyguard");
            Intent createConfirmDeviceCredentialIntent = keyguardManager != null ? keyguardManager.createConfirmDeviceCredentialIntent(rf6.M0(2131742293, null), null) : null;
            if (createConfirmDeviceCredentialIntent == null) {
                c("AUTH_UNAVAILABLE");
                return;
            }
            int i = syh.a;
            int i2 = i + 1;
            syh.a = i2;
            this.g = i;
            if (i2 > 22399) {
                syh.a = 22336;
            }
            this.e.startActivityForResult(createConfirmDeviceCredentialIntent, i);
        } catch (Exception e) {
            qe4.g(e, true);
            c("AUTH_UNAVAILABLE");
        }
    }

    public final void b() {
        FingerprintManager fingerprintManager = (FingerprintManager) this.e.getSystemService("fingerprint");
        if (fingerprintManager == null || !fingerprintManager.isHardwareDetected() || !fingerprintManager.hasEnrolledFingerprints()) {
            a();
            return;
        }
        this.h = new CancellationSignal();
        final byte b = 0;
        final byte b2 = 1;
        this.i = new AlertDialog.Builder(this.e).setTitle(rf6.M0(2131742293, null)).setMessage(rf6.M0(2131742312, null)).setNegativeButton(rf6.M0(2131752532, null), new DialogInterface.OnClickListener(this) { // from class: n85
            public final /* synthetic */ q85 b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                byte b3 = b;
                q85 q85Var = this.b;
                switch (b3) {
                    case 0:
                        q85Var.c("AUTH_CANCELED");
                        break;
                    default:
                        q85Var.a();
                        break;
                }
            }
        }).setPositiveButton(rf6.M0(2131742274, null), new DialogInterface.OnClickListener(this) { // from class: n85
            public final /* synthetic */ q85 b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                byte b3 = b2;
                q85 q85Var = this.b;
                switch (b3) {
                    case 0:
                        q85Var.c("AUTH_CANCELED");
                        break;
                    default:
                        q85Var.a();
                        break;
                }
            }
        }).setOnCancelListener(new kt0(this, (byte) 10)).show();
        fingerprintManager.authenticate(null, this.h, 0, new p85(this), new Handler(Looper.getMainLooper()));
    }

    public final void c(String str) {
        CountDownLatch countDownLatch = this.a;
        if (countDownLatch.getCount() == 0) {
            return;
        }
        this.c = str;
        countDownLatch.countDown();
    }

    public final void d() {
        this.h = new CancellationSignal();
        new BiometricPrompt.Builder(this.e).setTitle(rf6.M0(2131742293, null)).setAllowedAuthenticators(32783).build().authenticate(this.h, this.e.getMainExecutor(), new o85(this));
    }

    public final void e() {
        try {
            CancellationSignal cancellationSignal = this.h;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            AlertDialog alertDialog = this.i;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        this.i = null;
    }

    public final boolean f() {
        return (this.b || this.a.getCount() == 0) ? false : true;
    }
}
