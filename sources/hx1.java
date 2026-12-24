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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hx1(Object obj, int i, byte b) {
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
        boolean z;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i2 = ChatActivityEnterView.V7;
                if (b3 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    if (chatActivityEnterView.G7 == null) {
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
                    xz1Var.m(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                jg5 jg5Var = (jg5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b3);
                    jg5Var.j5 = Integer.valueOf(b3);
                }
                j41 j41Var = new j41(jg5Var.E, new m83());
                Resources resources = jg5Var.getContext().getResources();
                if (b3 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b3 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                j41Var.M(resources.getDrawable(i).mutate(), jg5.T0(b3)).k(jg5Var.b1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                if (znc.h(launchActivity.P).o()) {
                    try {
                        SharedPreferences e1 = pk7.e1();
                        if (((b3 == 2 || b3 == 1) && Math.abs(launchActivity.B1 - System.currentTimeMillis()) > 240000) || Math.abs(e1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) {
                            byte b4 = 4;
                            File B = uf4.B(4);
                            if (B != null) {
                                StatFs statFs = new StatFs(B.getAbsolutePath());
                                long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                                if (b3 > 0) {
                                    launchActivity.B1 = System.currentTimeMillis();
                                } else if (availableBlocksLong < 52428800) {
                                }
                                e1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                                bm.g3(new x66(launchActivity, b4));
                                break;
                            }
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                ck6 ck6Var = (ck6) obj;
                ck6Var.V.g1(0, -bm.M(b3));
                ck6Var.O0(false);
                break;
            case 4:
                uz6 uz6Var = (uz6) obj;
                try {
                    SQLiteCursor queryFinalized = uz6Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b3) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            uz6Var.E0[b3] = TLdeserialize.hash;
                            uz6Var.F0[b3] = TLdeserialize.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            zf4.g(e, true);
                            uz6Var.H0[b3] = true;
                            uz6Var.I0[b3] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                uz6Var.H0[b3] = true;
                uz6Var.I0[b3] = false;
                if (!z) {
                    bm.g3(new tw6(uz6Var, b2));
                    break;
                } else {
                    uz6Var.O(b3, false);
                    break;
                }
                break;
            case 5:
                ((cqc) obj).a(Integer.valueOf(b3));
                break;
            default:
                m0b m0bVar = (m0b) obj;
                za zaVar = m0bVar.a;
                if (zaVar != null) {
                    zaVar.k1(new rc3(m0bVar, b3));
                    break;
                }
                break;
        }
    }
}
