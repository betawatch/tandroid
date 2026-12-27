// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy1 implements bl, zb6, nbe {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a38 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gy1(rx1 rx1Var, vh7 vh7Var, wpa wpaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = wpaVar;
        this.b = z;
        this.d = vh7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = rx1Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        rh7 rh7Var = (rh7) this.f;
        float f = ChatActivityEnterView.s9;
        chatActivityEnterView.e(document, str, this.e, rh7Var, this.b, z, i, i2);
    }

    @Override // zb6
    public final void a(String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        pv pvVar = (pv) this.f;
        RectF rectF = ProfileActivity.o7;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !mv9.k0().contains(str)) || ((chat = profileActivity.I2) != null && ((chat.has_link || yg2.t0(chat)) && ("uk".equals(str) || "ru".equals(str)))));
        pvVar.run();
    }

    @Override // nbe
    public final void e(d4c d4cVar) {
        ((wpa) this.c).m0(this.b, (vh7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, d4cVar, (TwoStepVerificationActivity) this.e, (rx1) this.f);
    }

    public /* synthetic */ gy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, rh7 rh7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = rh7Var;
        this.b = z;
    }

    public /* synthetic */ gy1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, pv pvVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = pvVar;
    }
}
