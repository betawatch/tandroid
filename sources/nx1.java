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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nx1(Object obj, int i, byte b) {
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
                int i2 = ChatActivityEnterView.W7;
                if (b4 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.H7 == null) {
                        tz1Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.V0.setVisibility(8);
                    chatActivityEnterView.c2.removeView(chatActivityEnterView.V0);
                    if (chatActivityEnterView.v4) {
                        chatActivityEnterView.v4 = false;
                        chatActivityEnterView.V0 = null;
                    }
                }
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                td5 td5Var = (td5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b4);
                    td5Var.j5 = Integer.valueOf(b4);
                }
                h41 h41Var = new h41(td5Var.E, new a83());
                Resources resources = td5Var.getContext().getResources();
                if (b4 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b4 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                h41Var.M(resources.getDrawable(i).mutate(), td5.S0(b4)).k(td5Var.a1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
                if (uic.h(launchActivity.P).o()) {
                    try {
                        SharedPreferences e1 = qh7.e1();
                        if ((((b4 == 2 || b4 == 1) && Math.abs(launchActivity.x1 - System.currentTimeMillis()) > 240000) || Math.abs(e1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (A = df4.A(4)) != null) {
                            StatFs statFs = new StatFs(A.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b4 > 0) {
                                launchActivity.x1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            e1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            ul.e3(new e46(launchActivity, b2));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                lh6 lh6Var = (lh6) obj;
                lh6Var.V.g1(0, -ul.M(b4));
                lh6Var.N0(false);
                break;
            case 4:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                yt7.f(mediaController.i1).k(yt7.p2, Integer.valueOf(mediaController.h1), Integer.valueOf(b4 == 2 ? 1 : 0));
                break;
            case 5:
                yw6 yw6Var = (yw6) obj;
                try {
                    SQLiteCursor queryFinalized = yw6Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b4) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            yw6Var.E0[b4] = TLdeserialize.hash;
                            yw6Var.F0[b4] = TLdeserialize.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            if4.g(e, true);
                            yw6Var.H0[b4] = true;
                            yw6Var.I0[b4] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                yw6Var.H0[b4] = true;
                yw6Var.I0[b4] = false;
                if (!z) {
                    ul.e3(new xt6(yw6Var, b3));
                    break;
                } else {
                    yw6Var.N(b4, false);
                    break;
                }
                break;
            default:
                jwa jwaVar = (jwa) obj;
                ya yaVar = jwaVar.a;
                if (yaVar != null) {
                    yaVar.j1(new fc3(jwaVar, b4));
                    break;
                }
                break;
        }
    }
}
