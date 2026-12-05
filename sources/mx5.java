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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mx5 extends sd9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final j2a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ qx5 n;

    public mx5(qx5 qx5Var) {
        this.n = qx5Var;
        j2a j2aVar = new j2a(false);
        this.e = j2aVar;
        j2aVar.a = new x35((Object) this, (byte) 15);
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 1;
    }

    @Override // yd9
    public final int b() {
        int size = this.c.size();
        j2a j2aVar = this.e;
        int size2 = j2aVar.d.size();
        int size3 = j2aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // yd9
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        CharSequence charSequence;
        long j;
        j2a j2aVar = this.e;
        ArrayList arrayList = j2aVar.d;
        ArrayList arrayList2 = j2aVar.e;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((bh5) view).setText(ag6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        dh5 dh5Var = (dh5) view;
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
                String str = j2aVar.c;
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
                        spannableStringBuilder.setSpan(new jr4(lvb.q6, null), A1, length + A1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = dh5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            dh5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                qx5 qx5Var = this.n;
                lm6 lm6Var = qx5Var.J1;
                if (lm6Var == null || lm6Var.h(j) < 0) {
                    dh5Var.c(qx5Var.V1.h(j) >= 0, j2 == j);
                    dh5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    dh5Var.c(true, j2 == j);
                    dh5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = dh5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        dh5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new dh5(context, 1, 0, false);
        } else if (i == 2) {
            view = new tb((byte) 18, context, this);
        } else if (i != 4) {
            bh5 bh5Var = new bh5(context);
            jwb.h(lvb.e7, null, bh5Var);
            Drawable drawable = bh5Var.getResources().getDrawable(R.drawable.shadowdown);
            bh5Var.a = drawable;
            jwb.x(bh5Var, drawable, lvb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(bh5Var.getContext());
            bh5Var.b = textView;
            zt2.s(textView, 1, 14.0f);
            jwb.X(textView, lvb.Ri, null);
            textView.setGravity((ag6.a0 ? 5 : 3) | 16);
            bh5Var.addView(textView, j0f.d(-1, -1.0f, (ag6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = bh5Var;
        } else {
            view = new View(context);
        }
        return new dd9(view);
    }
}
