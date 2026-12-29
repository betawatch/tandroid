// default package

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.StatFs;
import java.io.File;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jx1(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File B;
        boolean z;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                if (b3 == 0) {
                    chatActivityEnterView.s3 = 0;
                }
                chatActivityEnterView.Z0 = null;
                pz1 pz1Var = chatActivityEnterView.Y0;
                if (pz1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        pz1Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.Y0.setVisibility(8);
                    chatActivityEnterView.f2.removeView(chatActivityEnterView.Y0);
                    if (chatActivityEnterView.y4) {
                        chatActivityEnterView.y4 = false;
                        chatActivityEnterView.Y0 = null;
                    }
                }
                zz1 zz1Var = chatActivityEnterView.R3;
                if (zz1Var != null) {
                    zz1Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                og5 og5Var = (og5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b3);
                    og5Var.m5 = Integer.valueOf(b3);
                }
                v41 v41Var = new v41(og5Var.H, new x73());
                Resources resources = og5Var.getContext().getResources();
                if (b3 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b3 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                v41Var.M(resources.getDrawable(i).mutate(), og5.T0(b3)).k(og5Var.b1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                if (t9f.h(launchActivity.S).o()) {
                    try {
                        SharedPreferences g1 = mk7.g1();
                        if ((((b3 == 2 || b3 == 1) && Math.abs(launchActivity.D1 - System.currentTimeMillis()) > 240000) || Math.abs(g1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (B = pg4.B(4)) != null) {
                            StatFs statFs = new StatFs(B.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b3 > 0) {
                                launchActivity.D1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            g1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            nm.h3(new t66(launchActivity, (byte) 11));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                lk6 lk6Var = (lk6) obj;
                lk6Var.Y.g1(0, -nm.M(b3));
                lk6Var.V0(false);
                break;
            case 4:
                zz6 zz6Var = (zz6) obj;
                try {
                    SQLiteCursor queryFinalized = zz6Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b3) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        d6d a = d6d.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (a instanceof e6d) {
                            zz6Var.H0[b3] = a.hash;
                            zz6Var.I0[b3] = a.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            ug4.g(e, true);
                            zz6Var.K0[b3] = true;
                            zz6Var.L0[b3] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                zz6Var.K0[b3] = true;
                zz6Var.L0[b3] = false;
                if (!z) {
                    nm.h3(new mz6(zz6Var, b2));
                    break;
                } else {
                    zz6Var.O(b3, false);
                    break;
                }
                break;
            case 5:
                ((ubf) obj).a(Integer.valueOf(b3));
                break;
            default:
                sya syaVar = (sya) obj;
                xa xaVar = syaVar.a;
                if (xaVar != null) {
                    xaVar.k1(new gc3(syaVar, b3));
                    break;
                }
                break;
        }
    }
}
