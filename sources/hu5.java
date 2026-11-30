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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hu5 extends k99 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final cy9 e;
    public int f;
    public Runnable h;
    public final /* synthetic */ lu5 n;

    public hu5(lu5 lu5Var) {
        this.n = lu5Var;
        cy9 cy9Var = new cy9(false);
        this.e = cy9Var;
        cy9Var.a = new b15((Object) this, (byte) 15);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 1;
    }

    @Override // r99
    public final int b() {
        int size = this.c.size();
        cy9 cy9Var = this.e;
        int size2 = cy9Var.d.size();
        int size3 = cy9Var.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // r99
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        CharSequence charSequence;
        long j;
        cy9 cy9Var = this.e;
        ArrayList arrayList = cy9Var.d;
        ArrayList arrayList2 = cy9Var.e;
        int i2 = na9Var.f;
        View view = na9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((wd5) view).setText(sc6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        zd5 zd5Var = (zd5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : fd2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = cy9Var.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int z1 = gl.z1(K, str);
                    if (z1 != -1) {
                        int length = str.length();
                        if (z1 == 0) {
                            length++;
                        } else {
                            z1++;
                        }
                        spannableStringBuilder.setSpan(new fp4(pqb.q6, null), z1, length + z1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = zd5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            zd5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                lu5 lu5Var = this.n;
                ej6 ej6Var = lu5Var.N1;
                if (ej6Var == null || ej6Var.h(j) < 0) {
                    zd5Var.c(lu5Var.Z1.h(j) >= 0, j2 == j);
                    zd5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    zd5Var.c(true, j2 == j);
                    zd5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = zd5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        zd5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new zd5(context, 1, 0, false);
        } else if (i == 2) {
            view = new sb((byte) 18, context, this);
        } else if (i != 4) {
            wd5 wd5Var = new wd5(context);
            nrb.h(pqb.e7, null, wd5Var);
            Drawable drawable = wd5Var.getResources().getDrawable(R.drawable.shadowdown);
            wd5Var.a = drawable;
            nrb.x(wd5Var, drawable, pqb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(wd5Var.getContext());
            wd5Var.b = textView;
            ks2.t(textView, 1, 14.0f);
            nrb.X(textView, pqb.Ri, null);
            textView.setGravity((sc6.a0 ? 5 : 3) | 16);
            wd5Var.addView(textView, que.d(-1, -1.0f, (sc6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = wd5Var;
        } else {
            view = new View(context);
        }
        return new v89(view);
    }
}
