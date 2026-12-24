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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kz1(Object obj, int i, byte b) {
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
                float f = ChatActivityEnterView.s9;
                if (b3 == 0) {
                    chatActivityEnterView.s3 = 0;
                }
                chatActivityEnterView.Z0 = null;
                q12 q12Var = chatActivityEnterView.Y0;
                if (q12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        q12Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.Y0.setVisibility(8);
                    chatActivityEnterView.f2.removeView(chatActivityEnterView.Y0);
                    if (chatActivityEnterView.y4) {
                        chatActivityEnterView.y4 = false;
                        chatActivityEnterView.Y0 = null;
                    }
                }
                a22 a22Var = chatActivityEnterView.R3;
                if (a22Var != null) {
                    a22Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                yl5 yl5Var = (yl5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b3);
                    yl5Var.m5 = Integer.valueOf(b3);
                }
                d61 d61Var = new d61(yl5Var.H, new bb3());
                Resources resources = yl5Var.getContext().getResources();
                if (b3 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b3 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                d61Var.M(resources.getDrawable(i).mutate(), yl5.T0(b3)).k(yl5Var.b1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.J1;
                if (hwc.h(launchActivity.S).o()) {
                    try {
                        SharedPreferences f1 = pq7.f1();
                        if (((b3 == 2 || b3 == 1) && Math.abs(launchActivity.E1 - System.currentTimeMillis()) > 240000) || Math.abs(f1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) {
                            byte b4 = 4;
                            File B = ok4.B(4);
                            if (B != null) {
                                StatFs statFs = new StatFs(B.getAbsolutePath());
                                long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                                if (b3 > 0) {
                                    launchActivity.E1 = System.currentTimeMillis();
                                } else if (availableBlocksLong < 52428800) {
                                }
                                f1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                                cn.g3(new zc6(launchActivity, b4));
                                break;
                            }
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                eq6 eq6Var = (eq6) obj;
                eq6Var.Y.g1(0, -cn.M(b3));
                eq6Var.V0(false);
                break;
            case 4:
                x57 x57Var = (x57) obj;
                try {
                    SQLiteCursor queryFinalized = x57Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b3) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            x57Var.H0[b3] = TLdeserialize.hash;
                            x57Var.I0[b3] = TLdeserialize.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            tk4.g(e, true);
                            x57Var.K0[b3] = true;
                            x57Var.L0[b3] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                x57Var.K0[b3] = true;
                x57Var.L0[b3] = false;
                if (!z) {
                    cn.g3(new w27(x57Var, b2));
                    break;
                } else {
                    x57Var.O(b3, false);
                    break;
                }
                break;
            case 5:
                ((kyc) obj).a(Integer.valueOf(b3));
                break;
            default:
                g8b g8bVar = (g8b) obj;
                za zaVar = g8bVar.a;
                if (zaVar != null) {
                    zaVar.k1(new kf3(g8bVar, b3));
                    break;
                }
                break;
        }
    }
}
