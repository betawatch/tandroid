// default package

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.StatFs;
import java.io.File;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jy1(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File A;
        boolean z;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.j9;
                if (b4 == 0) {
                    chatActivityEnterView.s3 = 0;
                }
                chatActivityEnterView.Z0 = null;
                s02 s02Var = chatActivityEnterView.Y0;
                if (s02Var != null) {
                    if (chatActivityEnterView.U8 == null) {
                        s02Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.Y0.setVisibility(8);
                    chatActivityEnterView.f2.removeView(chatActivityEnterView.Y0);
                    if (chatActivityEnterView.y4) {
                        chatActivityEnterView.y4 = false;
                        chatActivityEnterView.Y0 = null;
                    }
                }
                c12 c12Var = chatActivityEnterView.R3;
                if (c12Var != null) {
                    c12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b4);
                    rk5Var.m5 = Integer.valueOf(b4);
                }
                d51 d51Var = new d51(rk5Var.H, new x93());
                Resources resources = rk5Var.getContext().getResources();
                if (b4 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b4 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                d51Var.M(resources.getDrawable(i).mutate(), rk5.S0(b4)).k(rk5Var.a1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                if (ztc.h(launchActivity.S).o()) {
                    try {
                        SharedPreferences e1 = ep7.e1();
                        if ((((b4 == 2 || b4 == 1) && Math.abs(launchActivity.B1 - System.currentTimeMillis()) > 240000) || Math.abs(e1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (A = kj4.A(4)) != null) {
                            StatFs statFs = new StatFs(A.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b4 > 0) {
                                launchActivity.B1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            e1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            cm.f3(new sb6(launchActivity, b2));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                vo6 vo6Var = (vo6) obj;
                vo6Var.Y.g1(0, -cm.M(b4));
                vo6Var.V0(false);
                break;
            case 4:
                l47 l47Var = (l47) obj;
                try {
                    SQLiteCursor queryFinalized = l47Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b4) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            l47Var.H0[b4] = TLdeserialize.hash;
                            l47Var.I0[b4] = TLdeserialize.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            pj4.g(e, true);
                            l47Var.K0[b4] = true;
                            l47Var.L0[b4] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                l47Var.K0[b4] = true;
                l47Var.L0[b4] = false;
                if (!z) {
                    cm.f3(new k17(l47Var, b3));
                    break;
                } else {
                    l47Var.N(b4, false);
                    break;
                }
                break;
            default:
                k6b k6bVar = (k6b) obj;
                za zaVar = k6bVar.a;
                if (zaVar != null) {
                    zaVar.j1(new ge3(k6bVar, b4));
                    break;
                }
                break;
        }
    }
}
