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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uy5 extends xe9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final g3a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ yy5 n;

    public uy5(yy5 yy5Var) {
        this.n = yy5Var;
        g3a g3aVar = new g3a(false);
        this.e = g3aVar;
        g3aVar.a = new c35((Object) this, (byte) 16);
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 1;
    }

    @Override // df9
    public final int b() {
        int size = this.c.size();
        g3a g3aVar = this.e;
        int size2 = g3aVar.d.size();
        int size3 = g3aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // df9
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        CharSequence charSequence;
        long j;
        g3a g3aVar = this.e;
        ArrayList arrayList = g3aVar.d;
        ArrayList arrayList2 = g3aVar.e;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((ki5) view).setText(jh6.M0(2131749282, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        mi5 mi5Var = (mi5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : ve2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = g3aVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int B1 = am.B1(K, str);
                    if (B1 != -1) {
                        int length = str.length();
                        if (B1 == 0) {
                            length++;
                        } else {
                            B1++;
                        }
                        spannableStringBuilder.setSpan(new pr4(jwb.q6, null), B1, length + B1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = mi5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            mi5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                yy5 yy5Var = this.n;
                vn6 vn6Var = yy5Var.J1;
                if (vn6Var == null || vn6Var.h(j) < 0) {
                    mi5Var.c(yy5Var.V1.h(j) >= 0, j2 == j);
                    mi5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    mi5Var.c(true, j2 == j);
                    mi5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = mi5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        mi5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new mi5(context, 1, 0, false);
        } else if (i == 2) {
            view = new vb((byte) 18, context, this);
        } else if (i != 4) {
            ki5 ki5Var = new ki5(context);
            hxb.h(jwb.e7, null, ki5Var);
            Drawable drawable = ki5Var.getResources().getDrawable(R.drawable.shadowdown);
            ki5Var.a = drawable;
            hxb.x(ki5Var, drawable, jwb.Oi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(ki5Var.getContext());
            ki5Var.b = textView;
            ku2.s(textView, 1, 14.0f);
            hxb.X(textView, jwb.Pi, null);
            textView.setGravity((jh6.a0 ? 5 : 3) | 16);
            ki5Var.addView(textView, b1f.d(-1, -1.0f, (jh6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = ki5Var;
        } else {
            view = new View(context);
        }
        return new ie9(view);
    }
}
