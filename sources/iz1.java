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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iz1(Object obj, int i, byte b) {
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
                o12 o12Var = chatActivityEnterView.Y0;
                if (o12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        o12Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.Y0.setVisibility(8);
                    chatActivityEnterView.f2.removeView(chatActivityEnterView.Y0);
                    if (chatActivityEnterView.y4) {
                        chatActivityEnterView.y4 = false;
                        chatActivityEnterView.Y0 = null;
                    }
                }
                y12 y12Var = chatActivityEnterView.R3;
                if (y12Var != null) {
                    y12Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                ul5 ul5Var = (ul5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b3);
                    ul5Var.m5 = Integer.valueOf(b3);
                }
                b61 b61Var = new b61(ul5Var.H, new za3());
                Resources resources = ul5Var.getContext().getResources();
                if (b3 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b3 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                b61Var.M(resources.getDrawable(i).mutate(), ul5.T0(b3)).k(ul5Var.b1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                if (yuc.h(launchActivity.S).o()) {
                    try {
                        SharedPreferences g1 = cq7.g1();
                        if ((((b3 == 2 || b3 == 1) && Math.abs(launchActivity.D1 - System.currentTimeMillis()) > 240000) || Math.abs(g1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (B = mk4.B(4)) != null) {
                            StatFs statFs = new StatFs(B.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b3 > 0) {
                                launchActivity.D1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            g1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            cn.g3(new ad6(launchActivity, (byte) 11));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                bq6 bq6Var = (bq6) obj;
                bq6Var.Y.g1(0, -cn.M(b3));
                bq6Var.V0(false);
                break;
            case 4:
                i57 i57Var = (i57) obj;
                try {
                    SQLiteCursor queryFinalized = i57Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b3) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            i57Var.H0[b3] = TLdeserialize.hash;
                            i57Var.I0[b3] = TLdeserialize.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            rk4.g(e, true);
                            i57Var.K0[b3] = true;
                            i57Var.L0[b3] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                i57Var.K0[b3] = true;
                i57Var.L0[b3] = false;
                if (!z) {
                    cn.g3(new i27(i57Var, b2));
                    break;
                } else {
                    i57Var.O(b3, false);
                    break;
                }
                break;
            case 5:
                ((cxc) obj).a(Integer.valueOf(b3));
                break;
            default:
                h7b h7bVar = (h7b) obj;
                za zaVar = h7bVar.a;
                if (zaVar != null) {
                    zaVar.k1(new if3(h7bVar, b3));
                    break;
                }
                break;
        }
    }
}
