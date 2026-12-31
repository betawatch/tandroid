// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv1 implements qk, s26, def {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ss7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kv1(wu1 wu1Var, z77 z77Var, hba hbaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = hbaVar;
        this.b = z;
        this.d = z77Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = wu1Var;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        v77 v77Var = (v77) this.f;
        float f = ChatActivityEnterView.s9;
        chatActivityEnterView.d(document, str, this.e, v77Var, this.b, z, i, i2);
    }

    @Override // s26
    public final void a(String str) {
        iqb iqbVar;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        cv cvVar = (cv) this.f;
        RectF rectF = ProfileActivity.o7;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !mi9.j0().contains(str)) || ((iqbVar = profileActivity.I2) != null && ((iqbVar.has_link || gd2.t0(iqbVar)) && ("uk".equals(str) || "ru".equals(str)))));
        cvVar.run();
    }

    @Override // def
    public final void f(t0c t0cVar) {
        ((hba) this.c).m0(this.b, (z77) this.d, (TL_keyboard.KeyboardButtonProto) this.a, t0cVar, (TwoStepVerificationActivity) this.e, (wu1) this.f);
    }

    public /* synthetic */ kv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = v77Var;
        this.b = z;
    }

    public /* synthetic */ kv1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, cv cvVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = cvVar;
    }
}
