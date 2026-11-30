// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw1 implements hj, j16, zac {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hq7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pw1(cv1 cv1Var, a77 a77Var, kba kbaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = kbaVar;
        this.b = z;
        this.d = a77Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = cv1Var;
    }

    @Override // j16
    public final void a(String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        rt rtVar = (rt) this.f;
        RectF rectF = ProfileActivity.Z6;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !vh9.b0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || gd2.t0(chat)) && ("uk".equals(str) || "ru".equals(str)))));
        rtVar.run();
    }

    @Override // zac
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((kba) this.c).m0(this.b, (a77) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (cv1) this.f);
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        w67 w67Var = (w67) this.f;
        int i3 = ChatActivityEnterView.X7;
        chatActivityEnterView.e(document, str, this.e, w67Var, this.b, z, i, i2);
    }

    public /* synthetic */ pw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = w67Var;
        this.b = z;
    }

    public /* synthetic */ pw1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, rt rtVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = rtVar;
    }
}
