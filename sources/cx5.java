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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cx5 extends kc9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final b1a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ gx5 n;

    public cx5(gx5 gx5Var) {
        this.n = gx5Var;
        b1a b1aVar = new b1a(false);
        this.e = b1aVar;
        b1aVar.a = new n35((Object) this, (byte) 15);
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 1;
    }

    @Override // rc9
    public final int b() {
        int size = this.c.size();
        b1a b1aVar = this.e;
        int size2 = b1aVar.d.size();
        int size3 = b1aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // rc9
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        CharSequence charSequence;
        long j;
        b1a b1aVar = this.e;
        ArrayList arrayList = b1aVar.d;
        ArrayList arrayList2 = b1aVar.e;
        int i2 = od9Var.f;
        View view = od9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((sg5) view).setText(of6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        ug5 ug5Var = (ug5) view;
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
                String str = b1aVar.c;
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
                        spannableStringBuilder.setSpan(new zq4(wtb.q6, null), z1, length + z1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = ug5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            ug5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                gx5 gx5Var = this.n;
                zl6 zl6Var = gx5Var.J1;
                if (zl6Var == null || zl6Var.h(j) < 0) {
                    ug5Var.c(gx5Var.V1.h(j) >= 0, j2 == j);
                    ug5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    ug5Var.c(true, j2 == j);
                    ug5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = ug5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        ug5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new ug5(context, 1, 0, false);
        } else if (i == 2) {
            view = new tb((byte) 18, context, this);
        } else if (i != 4) {
            sg5 sg5Var = new sg5(context);
            uub.h(wtb.e7, null, sg5Var);
            Drawable drawable = sg5Var.getResources().getDrawable(R.drawable.shadowdown);
            sg5Var.a = drawable;
            uub.x(sg5Var, drawable, wtb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(sg5Var.getContext());
            sg5Var.b = textView;
            wt2.t(textView, 1, 14.0f);
            uub.X(textView, wtb.Ri, null);
            textView.setGravity((of6.a0 ? 5 : 3) | 16);
            sg5Var.addView(textView, sye.d(-1, -1.0f, (of6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = sg5Var;
        } else {
            view = new View(context);
        }
        return new vb9(view);
    }
}
