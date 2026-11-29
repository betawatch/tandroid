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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cv5 extends t99 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final ky9 e;
    public int f;
    public Runnable h;
    public final /* synthetic */ gv5 n;

    public cv5(gv5 gv5Var) {
        this.n = gv5Var;
        ky9 ky9Var = new ky9(false);
        this.e = ky9Var;
        ky9Var.a = new ux4((Object) this, (byte) 18);
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 1;
    }

    @Override // aa9
    public final int b() {
        int size = this.c.size();
        ky9 ky9Var = this.e;
        int size2 = ky9Var.d.size();
        int size3 = ky9Var.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // aa9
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        CharSequence charSequence;
        long j;
        ky9 ky9Var = this.e;
        ArrayList arrayList = ky9Var.d;
        ArrayList arrayList2 = ky9Var.e;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((se5) view).setText(nd6.M0(2131749274, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        ue5 ue5Var = (ue5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : de2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = ky9Var.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int y1 = hm.y1(K, str);
                    if (y1 != -1) {
                        int length = str.length();
                        if (y1 == 0) {
                            length++;
                        } else {
                            y1++;
                        }
                        spannableStringBuilder.setSpan(new kp4(brb.q6, null), y1, length + y1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = ue5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            ue5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                gv5 gv5Var = this.n;
                zj6 zj6Var = gv5Var.N1;
                if (zj6Var == null || zj6Var.h(j) < 0) {
                    ue5Var.c(gv5Var.Z1.h(j) >= 0, j2 == j);
                    ue5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    ue5Var.c(true, j2 == j);
                    ue5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = ue5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        ue5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new ue5(context, 1, 0, false);
        } else if (i == 2) {
            view = new tb((byte) 18, context, this);
        } else if (i != 4) {
            se5 se5Var = new se5(context);
            asb.h(brb.e7, null, se5Var);
            Drawable drawable = se5Var.getResources().getDrawable(R.drawable.shadowdown);
            se5Var.a = drawable;
            asb.x(se5Var, drawable, brb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(se5Var.getContext());
            se5Var.b = textView;
            ht2.t(textView, 1, 14.0f);
            asb.X(textView, brb.Ri, null);
            textView.setGravity((nd6.a0 ? 5 : 3) | 16);
            se5Var.addView(textView, dve.d(-1, -1.0f, (nd6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = se5Var;
        } else {
            view = new View(context);
        }
        return new e99(view);
    }
}
