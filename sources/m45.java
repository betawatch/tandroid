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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m45 {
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
            Intent createConfirmDeviceCredentialIntent = keyguardManager != null ? keyguardManager.createConfirmDeviceCredentialIntent(sc6.M0(2131742593, null), null) : null;
            if (createConfirmDeviceCredentialIntent == null) {
                c("AUTH_UNAVAILABLE");
                return;
            }
            int i = qqe.a;
            int i2 = i + 1;
            qqe.a = i2;
            this.g = i;
            if (i2 > 22399) {
                qqe.a = 22336;
            }
            this.e.startActivityForResult(createConfirmDeviceCredentialIntent, i);
        } catch (Exception e) {
            yc4.g(e, true);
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
        this.i = new AlertDialog.Builder(this.e).setTitle(sc6.M0(2131742593, null)).setMessage(sc6.M0(2131742612, null)).setNegativeButton(sc6.M0(2131752562, null), new DialogInterface.OnClickListener(this) { // from class: j45
            public final /* synthetic */ m45 b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                byte b3 = b;
                m45 m45Var = this.b;
                switch (b3) {
                    case 0:
                        m45Var.c("AUTH_CANCELED");
                        break;
                    default:
                        m45Var.a();
                        break;
                }
            }
        }).setPositiveButton(sc6.M0(2131742588, null), new DialogInterface.OnClickListener(this) { // from class: j45
            public final /* synthetic */ m45 b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                byte b3 = b2;
                m45 m45Var = this.b;
                switch (b3) {
                    case 0:
                        m45Var.c("AUTH_CANCELED");
                        break;
                    default:
                        m45Var.a();
                        break;
                }
            }
        }).setOnCancelListener(new cs0(this, (byte) 9)).show();
        fingerprintManager.authenticate(null, this.h, 0, new l45(this), new Handler(Looper.getMainLooper()));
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
        new BiometricPrompt.Builder(this.e).setTitle(sc6.M0(2131742593, null)).setAllowedAuthenticators(32783).build().authenticate(this.h, this.e.getMainExecutor(), new k45(this));
    }

    public final void e() {
        try {
            CancellationSignal cancellationSignal = this.h;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            AlertDialog alertDialog = this.i;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        this.i = null;
    }

    public final boolean f() {
        return (this.b || this.a.getCount() == 0) ? false : true;
    }
}
