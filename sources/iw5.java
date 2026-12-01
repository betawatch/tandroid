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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class iw5 extends tb9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final m0a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ mw5 n;

    public iw5(mw5 mw5Var) {
        this.n = mw5Var;
        m0a m0aVar = new m0a(false);
        this.e = m0aVar;
        m0aVar.a = new t25((Object) this, (byte) 15);
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 1;
    }

    @Override // cc9
    public final int b() {
        int size = this.c.size();
        m0a m0aVar = this.e;
        int size2 = m0aVar.d.size();
        int size3 = m0aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // cc9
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        CharSequence charSequence;
        long j;
        m0a m0aVar = this.e;
        ArrayList arrayList = m0aVar.d;
        ArrayList arrayList2 = m0aVar.e;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((yf5) view).setText(ue6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        ag5 ag5Var = (ag5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : ae2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = m0aVar.c;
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
                        spannableStringBuilder.setSpan(new gq4(etb.q6, null), z1, length + z1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = ag5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            ag5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                mw5 mw5Var = this.n;
                fl6 fl6Var = mw5Var.J1;
                if (fl6Var == null || fl6Var.h(j) < 0) {
                    ag5Var.c(mw5Var.V1.h(j) >= 0, j2 == j);
                    ag5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    ag5Var.c(true, j2 == j);
                    ag5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = ag5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        ag5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new ag5(context, 1, 0, false);
        } else if (i == 2) {
            view = new sb((byte) 18, context, this);
        } else if (i != 4) {
            yf5 yf5Var = new yf5(context);
            cub.h(etb.e7, null, yf5Var);
            Drawable drawable = yf5Var.getResources().getDrawable(R.drawable.shadowdown);
            yf5Var.a = drawable;
            cub.x(yf5Var, drawable, etb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(yf5Var.getContext());
            yf5Var.b = textView;
            et2.s(textView, 1, 14.0f);
            cub.X(textView, etb.Ri, null);
            textView.setGravity((ue6.a0 ? 5 : 3) | 16);
            yf5Var.addView(textView, vxe.d(-1, -1.0f, (ue6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = yf5Var;
        } else {
            view = new View(context);
        }
        return new eb9(view);
    }
}
