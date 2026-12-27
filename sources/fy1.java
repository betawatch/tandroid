// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy1 implements bl, xb6, bae {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m28 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fy1(qx1 qx1Var, hh7 hh7Var, xoa xoaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = xoaVar;
        this.b = z;
        this.d = hh7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = qx1Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        dh7 dh7Var = (dh7) this.f;
        float f = ChatActivityEnterView.s9;
        chatActivityEnterView.e(document, str, this.e, dh7Var, this.b, z, i, i2);
    }

    @Override // xb6
    public final void a(String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        pv pvVar = (pv) this.f;
        RectF rectF = ProfileActivity.o7;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !nu9.k0().contains(str)) || ((chat = profileActivity.I2) != null && ((chat.has_link || xg2.t0(chat)) && ("uk".equals(str) || "ru".equals(str)))));
        pvVar.run();
    }

    @Override // bae
    public final void e(w2c w2cVar) {
        ((xoa) this.c).m0(this.b, (hh7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, w2cVar, (TwoStepVerificationActivity) this.e, (qx1) this.f);
    }

    public /* synthetic */ fy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = dh7Var;
        this.b = z;
    }

    public /* synthetic */ fy1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, pv pvVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = pvVar;
    }
}
