// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox1 implements bk, g66, bkc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ tw7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ox1(zv1 zv1Var, fc7 fc7Var, pia piaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = piaVar;
        this.b = z;
        this.d = fc7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = zv1Var;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        bc7 bc7Var = (bc7) this.f;
        int i3 = ChatActivityEnterView.V7;
        chatActivityEnterView.e(document, str, this.e, bc7Var, this.b, z, i, i2);
    }

    @Override // g66
    public final void a(String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        pu puVar = (pu) this.f;
        RectF rectF = ProfileActivity.g7;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !yo9.c0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || bf2.t0(chat)) && ("uk".equals(str) || "ru".equals(str)))));
        puVar.run();
    }

    @Override // bkc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((pia) this.c).m0(this.b, (fc7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (zv1) this.f);
    }

    public /* synthetic */ ox1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = bc7Var;
        this.b = z;
    }

    public /* synthetic */ ox1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, pu puVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = puVar;
    }
}
