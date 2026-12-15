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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qz5 extends zf9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final m4a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ uz5 n;

    public qz5(uz5 uz5Var) {
        this.n = uz5Var;
        m4a m4aVar = new m4a(false);
        this.e = m4aVar;
        m4aVar.a = new x55((Object) this, (byte) 15);
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 1;
    }

    @Override // fg9
    public final int b() {
        int size = this.c.size();
        m4a m4aVar = this.e;
        int size2 = m4aVar.d.size();
        int size3 = m4aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // fg9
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        CharSequence charSequence;
        long j;
        m4a m4aVar = this.e;
        ArrayList arrayList = m4aVar.d;
        ArrayList arrayList2 = m4aVar.e;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((fj5) view).setText(fi6.M0(2131749273, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        hj5 hj5Var = (hj5) view;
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
                String str = m4aVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int B1 = bm.B1(K, str);
                    if (B1 != -1) {
                        int length = str.length();
                        if (B1 == 0) {
                            length++;
                        } else {
                            B1++;
                        }
                        spannableStringBuilder.setSpan(new cs4(vxb.k6, null), B1, length + B1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = hj5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            hj5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                uz5 uz5Var = this.n;
                ro6 ro6Var = uz5Var.J1;
                if (ro6Var == null || ro6Var.h(j) < 0) {
                    hj5Var.c(uz5Var.V1.h(j) >= 0, j2 == j);
                    hj5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    hj5Var.c(true, j2 == j);
                    hj5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = hj5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        hj5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new hj5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            fj5 fj5Var = new fj5(context);
            xyb.h(vxb.Y6, null, fj5Var);
            Drawable drawable = fj5Var.getResources().getDrawable(R.drawable.shadowdown);
            fj5Var.a = drawable;
            xyb.x(fj5Var, drawable, vxb.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(fj5Var.getContext());
            fj5Var.b = textView;
            zu2.r(textView, 1, 14.0f);
            xyb.X(textView, vxb.Ji, null);
            textView.setGravity((fi6.a0 ? 5 : 3) | 16);
            fj5Var.addView(textView, x2f.d(-1, -1.0f, (fi6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = fj5Var;
        } else {
            view = new View(context);
        }
        return new kf9(view);
    }
}
