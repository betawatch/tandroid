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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File z;
        boolean z2;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i2 = ChatActivityEnterView.f8;
                if (b4 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    if (chatActivityEnterView.Q7 == null) {
                        mz1Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.V0.setVisibility(8);
                    chatActivityEnterView.c2.removeView(chatActivityEnterView.V0);
                    if (chatActivityEnterView.v4) {
                        chatActivityEnterView.v4 = false;
                        chatActivityEnterView.V0 = null;
                    }
                }
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.o(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                db5 db5Var = (db5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b4);
                    db5Var.n5 = Integer.valueOf(b4);
                }
                d41 d41Var = new d41(db5Var.F, new e73());
                Resources resources = db5Var.getContext().getResources();
                if (b4 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b4 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                d41Var.M(resources.getDrawable(i).mutate(), db5.Y0(b4)).k(db5Var.g1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
                if (aec.h(launchActivity.P).o()) {
                    try {
                        SharedPreferences f1 = ye7.f1();
                        if ((((b4 == 2 || b4 == 1) && Math.abs(launchActivity.x1 - System.currentTimeMillis()) > 240000) || Math.abs(f1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (z = ad4.z(4)) != null) {
                            StatFs statFs = new StatFs(z.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b4 > 0) {
                                launchActivity.x1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            f1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            hm.c3(new p16(launchActivity, b2));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                te6 te6Var = (te6) obj;
                te6Var.V.g1(0, -hm.L(b4));
                te6Var.N0(false);
                break;
            case 4:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                op7.f(mediaController.i1).k(op7.n2, Integer.valueOf(mediaController.h1), Integer.valueOf(b4 == 2 ? 1 : 0));
                break;
            default:
                iu6 iu6Var = (iu6) obj;
                try {
                    SQLiteCursor queryFinalized = iu6Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b4) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z2 = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            iu6Var.E0[b4] = TLdeserialize.hash;
                            iu6Var.F0[b4] = TLdeserialize.statuses;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            fd4.g(e, true);
                            iu6Var.H0[b4] = true;
                            iu6Var.I0[b4] = false;
                            if (!z2) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                }
                iu6Var.H0[b4] = true;
                iu6Var.I0[b4] = false;
                if (!z2) {
                    hm.c3(new gr6(iu6Var, b3));
                    break;
                } else {
                    iu6Var.N(b4, false);
                    break;
                }
                break;
        }
    }
}
