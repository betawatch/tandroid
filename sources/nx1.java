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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                int i2 = ChatActivityEnterView.U7;
                if (b4 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.F7 == null) {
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
                    e02Var.j(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                sf5 sf5Var = (sf5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b4);
                    sf5Var.j5 = Integer.valueOf(b4);
                }
                m41 m41Var = new m41(sf5Var.E, new r83());
                Resources resources = sf5Var.getContext().getResources();
                if (b4 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b4 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                m41Var.M(resources.getDrawable(i).mutate(), sf5.S0(b4)).k(sf5Var.a1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.D1;
                if (wkc.h(launchActivity.P).o()) {
                    try {
                        SharedPreferences e1 = ij7.e1();
                        if ((((b4 == 2 || b4 == 1) && Math.abs(launchActivity.y1 - System.currentTimeMillis()) > 240000) || Math.abs(e1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (A = uf4.A(4)) != null) {
                            StatFs statFs = new StatFs(A.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b4 > 0) {
                                launchActivity.y1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            e1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            bm.f3(new i66(launchActivity, b2));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                lj6 lj6Var = (lj6) obj;
                lj6Var.V.g1(0, -bm.M(b4));
                lj6Var.O0(false);
                break;
            case 4:
                my6 my6Var = (my6) obj;
                try {
                    SQLiteCursor queryFinalized = my6Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b4) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        TL_account.EmojiStatuses TLdeserialize = TL_account.EmojiStatuses.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize instanceof TL_account.TL_emojiStatuses) {
                            my6Var.E0[b4] = TLdeserialize.hash;
                            my6Var.F0[b4] = TLdeserialize.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            zf4.g(e, true);
                            my6Var.H0[b4] = true;
                            my6Var.I0[b4] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                my6Var.H0[b4] = true;
                my6Var.I0[b4] = false;
                if (!z) {
                    bm.f3(new lv6(my6Var, b3));
                    break;
                } else {
                    my6Var.N(b4, false);
                    break;
                }
                break;
            default:
                iya iyaVar = (iya) obj;
                za zaVar = iyaVar.a;
                if (zaVar != null) {
                    zaVar.j1(new wc3(iyaVar, b4));
                    break;
                }
                break;
        }
    }
}
