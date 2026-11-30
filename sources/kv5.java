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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kv5 extends qa9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final jz9 e;
    public int f;
    public Runnable h;
    public final /* synthetic */ ov5 n;

    public kv5(ov5 ov5Var) {
        this.n = ov5Var;
        jz9 jz9Var = new jz9(false);
        this.e = jz9Var;
        jz9Var.a = new n25((Object) this, (byte) 14);
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 1;
    }

    @Override // xa9
    public final int b() {
        int size = this.c.size();
        jz9 jz9Var = this.e;
        int size2 = jz9Var.d.size();
        int size3 = jz9Var.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // xa9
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        CharSequence charSequence;
        long j;
        jz9 jz9Var = this.e;
        ArrayList arrayList = jz9Var.d;
        ArrayList arrayList2 = jz9Var.e;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((af5) view).setText(xd6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        df5 df5Var = (df5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : gd2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = jz9Var.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int z1 = hl.z1(K, str);
                    if (z1 != -1) {
                        int length = str.length();
                        if (z1 == 0) {
                            length++;
                        } else {
                            z1++;
                        }
                        spannableStringBuilder.setSpan(new kp4(xrb.q6, null), z1, length + z1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = df5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            df5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                ov5 ov5Var = this.n;
                ik6 ik6Var = ov5Var.N1;
                if (ik6Var == null || ik6Var.h(j) < 0) {
                    df5Var.c(ov5Var.Z1.h(j) >= 0, j2 == j);
                    df5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    df5Var.c(true, j2 == j);
                    df5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = df5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        df5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new df5(context, 1, 0, false);
        } else if (i == 2) {
            view = new tb((byte) 18, context, this);
        } else if (i != 4) {
            af5 af5Var = new af5(context);
            vsb.h(xrb.e7, null, af5Var);
            Drawable drawable = af5Var.getResources().getDrawable(R.drawable.shadowdown);
            af5Var.a = drawable;
            vsb.x(af5Var, drawable, xrb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(af5Var.getContext());
            af5Var.b = textView;
            ls2.s(textView, 1, 14.0f);
            vsb.X(textView, xrb.Ri, null);
            textView.setGravity((xd6.a0 ? 5 : 3) | 16);
            af5Var.addView(textView, rwe.d(-1, -1.0f, (xd6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = af5Var;
        } else {
            view = new View(context);
        }
        return new ba9(view);
    }
}
