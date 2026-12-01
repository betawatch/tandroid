// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx1 implements gj, h26, ecc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jr7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bx1(ov1 ov1Var, a87 a87Var, nca ncaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = ncaVar;
        this.b = z;
        this.d = a87Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = ov1Var;
    }

    @Override // h26
    public final void a(String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        qt qtVar = (qt) this.f;
        RectF rectF = ProfileActivity.Z6;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !zi9.b0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || ae2.t0(chat)) && ("uk".equals(str) || "ru".equals(str)))));
        qtVar.run();
    }

    @Override // ecc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((nca) this.c).m0(this.b, (a87) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (ov1) this.f);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        w77 w77Var = (w77) this.f;
        int i3 = ChatActivityEnterView.X7;
        chatActivityEnterView.e(document, str, this.e, w77Var, this.b, z, i, i2);
    }

    public /* synthetic */ bx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, w77 w77Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = w77Var;
        this.b = z;
    }

    public /* synthetic */ bx1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, qt qtVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = qtVar;
    }
}
