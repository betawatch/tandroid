// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dx5 extends lc9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final c1a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ hx5 n;

    public dx5(hx5 hx5Var) {
        this.n = hx5Var;
        c1a c1aVar = new c1a(false);
        this.e = c1aVar;
        c1aVar.a = new o35((Object) this, (byte) 15);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 1;
    }

    @Override // sc9
    public final int b() {
        int size = this.c.size();
        c1a c1aVar = this.e;
        int size2 = c1aVar.d.size();
        int size3 = c1aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.f - 1) {
            return 4;
        }
        return i + (-1) == this.e.d.size() + this.c.size() ? 0 : 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r13.toString().startsWith("@" + r6) == false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        CharSequence charSequence;
        long j;
        c1a c1aVar = this.e;
        ArrayList arrayList = c1aVar.d;
        ArrayList arrayList2 = c1aVar.e;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((tg5) view).setText(pf6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        vg5 vg5Var = (vg5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : ne2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = c1aVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int z1 = ol.z1(K, str);
                    if (z1 != -1) {
                        int length = str.length();
                        if (z1 == 0) {
                            length++;
                        } else {
                            z1++;
                        }
                        spannableStringBuilder.setSpan(new ar4(xtb.q6, null), z1, length + z1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = vg5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            vg5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                hx5 hx5Var = this.n;
                am6 am6Var = hx5Var.J1;
                if (am6Var == null || am6Var.h(j) < 0) {
                    vg5Var.c(hx5Var.V1.h(j) >= 0, j2 == j);
                    vg5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    vg5Var.c(true, j2 == j);
                    vg5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = vg5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        vg5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new vg5(context, 1, 0, false);
        } else if (i == 2) {
            view = new tb((byte) 18, context, this);
        } else if (i != 4) {
            tg5 tg5Var = new tg5(context);
            vub.h(xtb.e7, null, tg5Var);
            Drawable drawable = tg5Var.getResources().getDrawable(R.drawable.shadowdown);
            tg5Var.a = drawable;
            vub.x(tg5Var, drawable, xtb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(tg5Var.getContext());
            tg5Var.b = textView;
            wt2.t(textView, 1, 14.0f);
            vub.X(textView, xtb.Ri, null);
            textView.setGravity((pf6.a0 ? 5 : 3) | 16);
            tg5Var.addView(textView, tye.d(-1, -1.0f, (pf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = tg5Var;
        } else {
            view = new View(context);
        }
        return new wb9(view);
    }
}
