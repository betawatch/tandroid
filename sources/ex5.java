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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ex5 extends lc9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final c1a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ ix5 n;

    public ex5(ix5 ix5Var) {
        this.n = ix5Var;
        c1a c1aVar = new c1a(false);
        this.e = c1aVar;
        c1aVar.a = new p35((Object) this, (byte) 15);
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
            ((ug5) view).setText(qf6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        wg5 wg5Var = (wg5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : oe2.K((TLRPC.Chat) tLObject, false);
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
                    int A1 = pl.A1(K, str);
                    if (A1 != -1) {
                        int length = str.length();
                        if (A1 == 0) {
                            length++;
                        } else {
                            A1++;
                        }
                        spannableStringBuilder.setSpan(new br4(wtb.q6, null), A1, length + A1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = wg5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            wg5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                ix5 ix5Var = this.n;
                bm6 bm6Var = ix5Var.J1;
                if (bm6Var == null || bm6Var.h(j) < 0) {
                    wg5Var.c(ix5Var.V1.h(j) >= 0, j2 == j);
                    wg5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    wg5Var.c(true, j2 == j);
                    wg5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = wg5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        wg5Var.d(tLObject, charSequence2, charSequence);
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
            view = new wg5(context, 1, 0, false);
        } else if (i == 2) {
            view = new tb((byte) 18, context, this);
        } else if (i != 4) {
            ug5 ug5Var = new ug5(context);
            uub.h(wtb.e7, null, ug5Var);
            Drawable drawable = ug5Var.getResources().getDrawable(R.drawable.shadowdown);
            ug5Var.a = drawable;
            uub.x(ug5Var, drawable, wtb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(ug5Var.getContext());
            ug5Var.b = textView;
            zt2.s(textView, 1, 14.0f);
            uub.X(textView, wtb.Ri, null);
            textView.setGravity((qf6.a0 ? 5 : 3) | 16);
            ug5Var.addView(textView, sye.d(-1, -1.0f, (qf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = ug5Var;
        } else {
            view = new View(context);
        }
        return new wb9(view);
    }
}
