// default package

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.StatFs;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ix1(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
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
                int i2 = ChatActivityEnterView.Y7;
                if (b4 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null) {
                    if (chatActivityEnterView.J7 == null) {
                        oz1Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.V0.setVisibility(8);
                    chatActivityEnterView.c2.removeView(chatActivityEnterView.V0);
                    if (chatActivityEnterView.v4) {
                        chatActivityEnterView.v4 = false;
                        chatActivityEnterView.V0 = null;
                    }
                }
                zz1 zz1Var = chatActivityEnterView.O3;
                if (zz1Var != null) {
                    zz1Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                ed5 ed5Var = (ed5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b4);
                    ed5Var.j5 = Integer.valueOf(b4);
                }
                b41 b41Var = new b41(ed5Var.E, new v73());
                Resources resources = ed5Var.getContext().getResources();
                if (b4 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b4 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                b41Var.M(resources.getDrawable(i).mutate(), ed5.S0(b4)).k(ed5Var.a1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
                if (ygc.h(launchActivity.P).o()) {
                    try {
                        SharedPreferences e1 = zg7.e1();
                        if ((((b4 == 2 || b4 == 1) && Math.abs(launchActivity.x1 - System.currentTimeMillis()) > 240000) || Math.abs(e1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (A = qe4.A(4)) != null) {
                            StatFs statFs = new StatFs(A.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b4 > 0) {
                                launchActivity.x1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            e1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            ol.d3(new p36(launchActivity, b2));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                vg6 vg6Var = (vg6) obj;
                vg6Var.V.g1(0, -ol.M(b4));
                vg6Var.N0(false);
                break;
            case 4:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                es7.f(mediaController.i1).k(es7.n2, Integer.valueOf(mediaController.h1), Integer.valueOf(b4 == 2 ? 1 : 0));
                break;
            default:
                hw6 hw6Var = (hw6) obj;
                try {
                    SQLiteCursor queryFinalized = hw6Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b4) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            hw6Var.E0[b4] = TLdeserialize.hash;
                            hw6Var.F0[b4] = TLdeserialize.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            ve4.g(e, true);
                            hw6Var.H0[b4] = true;
                            hw6Var.I0[b4] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                hw6Var.H0[b4] = true;
                hw6Var.I0[b4] = false;
                if (!z) {
                    ol.d3(new gt6(hw6Var, b3));
                    break;
                } else {
                    hw6Var.N(b4, false);
                    break;
                }
                break;
        }
    }
}
