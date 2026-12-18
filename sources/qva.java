// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qva extends an9 {
    public int K;
    public pva L;
    public int N;
    public final /* synthetic */ tva O;
    public final Context c;
    public final ova e;
    public nva f;
    public nva h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int H = -1;
    public int I = -1;
    public int J = -1;
    public boolean M = false;

    public qva(tva tvaVar, Context context) {
        this.O = tvaVar;
        this.c = context;
        ova ovaVar = new ova(false);
        this.e = ovaVar;
        ovaVar.a = new kf8(this, (byte) 23);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            nva nvaVar = this.h;
            if (nvaVar != null) {
                cm.r(nvaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.O.x0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.O.C0();
                this.r = -1;
                this.M = false;
            } else {
                this.M = true;
                int i = this.r + 1;
                this.r = i;
                this.O.K1.e(true, true);
                iu3 iu3Var = Utilities.g;
                nva nvaVar2 = new nva(this, str, i, b);
                this.f = nvaVar2;
                iu3Var.c(nvaVar2, 300L);
            }
            this.O.x0(false);
        }
    }

    @Override // gn9
    public final int b() {
        this.K = 0;
        this.x = -1;
        this.y = -1;
        this.I = -1;
        this.J = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.K;
        if (!isEmpty) {
            int i2 = i + 1;
            this.K = i2;
            this.H = i;
            int size = this.e.d.size() + this.d.size() + i2;
            this.K = size;
            if (size == 1) {
                this.H = -1;
                this.K = 0;
                this.N = 0;
                return 0;
            }
            int i3 = size + 1;
            this.K = i3;
            this.J = size;
            this.N = i3;
            return i3;
        }
        this.H = i;
        this.K = i + 2;
        this.x = i + 1;
        tva tvaVar = this.O;
        if (tvaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = tvaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == this.J) {
            return 4;
        }
        if (i == this.H) {
            return 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.y) {
            return 3;
        }
        return TextUtils.isEmpty(this.n) ? 0 : 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.text.SpannableStringBuilder] */
    @Override // gn9
    public final void t(co9 co9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int B1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int B12;
        tva tvaVar = this.O;
        cu6 cu6Var = tvaVar.O1;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((bn9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ova ovaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                iva ivaVar = (iva) arrayList.get(i3);
                j2 = ivaVar.a.id;
                str2 = ivaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) ovaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = gz2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = ovaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (B1 = cm.B1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new bw4(j6c.k6, tvaVar.K0), B1, str3.length() + B1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof cb9) {
                cb9 cb9Var = (cb9) view;
                cb9Var.x(tLObject3, null, str2, null, false, false);
                cb9Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof xva) {
                    ((xva) view).c(j2, cu6Var.h(j2) >= 0, str4);
                    return;
                }
                return;
            }
        }
        int i4 = this.I;
        if (i4 < 0 || i < i4) {
            tLObject = null;
            charSequence = null;
            tL_encryptedChat = null;
            j3 = 0;
        } else {
            TLObject tLObject4 = ((zq3) tvaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = gz2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = ep7.s1(tvaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = gz2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = ovaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (B12 = cm.B1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new bw4(j6c.k6, tvaVar.K0), B12, str5.length() + B12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof cb9) {
            cb9 cb9Var2 = (cb9) view;
            cb9Var2.x(tLObject, tL_encryptedChat, charSequence, null, false, false);
            cb9Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof xva) {
                ((xva) view).c(j3, cu6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        tva tvaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                a7c a7cVar = new a7c(context, tvaVar.K0, (byte) 11);
                a7cVar.setItemAnimator(null);
                a7cVar.setLayoutAnimation(null);
                zs zsVar = new zs((byte) 17);
                zsVar.i1(0);
                a7cVar.setLayoutManager(zsVar);
                pva pvaVar = new pva(this, context, tvaVar.a, tvaVar.K0);
                this.L = pvaVar;
                a7cVar.setAdapter(pvaVar);
                a7cVar.setOnItemClickListener(new fj9(this, (byte) 9));
                view2 = a7cVar;
            } else if (i == 3) {
                og5 og5Var = new og5(context, tvaVar.K0);
                og5Var.setTextColor(j6c.Z6);
                m7c.h(j6c.Y6, tvaVar.K0, og5Var);
                og5Var.setText(on6.M0(2131745976, null));
                view = og5Var;
            } else if (i == 4) {
                view2 = new l69((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new on9(-1, cm.M((!tvaVar.b2 || tvaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View xvaVar = new xva(0, tvaVar.K0, context);
                xvaVar.setLayoutParams(new on9(-1, cm.M(100.0f)));
                view = xvaVar;
            }
            view = view2;
        } else {
            cb9 cb9Var = new cb9(context, tvaVar.K0);
            cb9Var.I0 = true;
            cb9Var.p0 = true;
            view = cb9Var;
        }
        return new lm9(view);
    }
}
