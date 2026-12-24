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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g06 extends ai9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final m6a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ k06 n;

    public g06(k06 k06Var) {
        this.n = k06Var;
        m6a m6aVar = new m6a(false);
        this.e = m6aVar;
        m6aVar.a = new c45((Object) this, (byte) 16);
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 1;
    }

    @Override // gi9
    public final int b() {
        int size = this.c.size();
        m6a m6aVar = this.e;
        int size2 = m6aVar.d.size();
        int size3 = m6aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // gi9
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        CharSequence charSequence;
        long j;
        m6a m6aVar = this.e;
        ArrayList arrayList = m6aVar.d;
        ArrayList arrayList2 = m6aVar.e;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((vj5) view).setText(wi6.M0(2131749224, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        xj5 xj5Var = (xj5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : bf2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = m6aVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int C1 = bm.C1(K, str);
                    if (C1 != -1) {
                        int length = str.length();
                        if (C1 == 0) {
                            length++;
                        } else {
                            C1++;
                        }
                        spannableStringBuilder.setSpan(new fs4(p0c.k6, null), C1, length + C1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = xj5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            xj5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                k06 k06Var = this.n;
                kp6 kp6Var = k06Var.J1;
                if (kp6Var == null || kp6Var.h(j) < 0) {
                    xj5Var.c(k06Var.V1.h(j) >= 0, j2 == j);
                    xj5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    xj5Var.c(true, j2 == j);
                    xj5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = xj5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        xj5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new xj5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            vj5 vj5Var = new vj5(context);
            r1c.h(p0c.Y6, null, vj5Var);
            Drawable drawable = vj5Var.getResources().getDrawable(R.drawable.shadowdown);
            vj5Var.a = drawable;
            r1c.x(vj5Var, drawable, p0c.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(vj5Var.getContext());
            vj5Var.b = textView;
            xu2.r(textView, 1, 14.0f);
            r1c.X(textView, p0c.Ji, null);
            textView.setGravity((wi6.a0 ? 5 : 3) | 16);
            vj5Var.addView(textView, o6f.d(-1, -1.0f, (wi6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = vj5Var;
        } else {
            view = new View(context);
        }
        return new lh9(view);
    }
}
