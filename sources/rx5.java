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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rx5 extends be9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final u2a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ vx5 n;

    public rx5(vx5 vx5Var) {
        this.n = vx5Var;
        u2a u2aVar = new u2a(false);
        this.e = u2aVar;
        u2aVar.a = new d45((Object) this, (byte) 15);
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 1;
    }

    @Override // ie9
    public final int b() {
        int size = this.c.size();
        u2a u2aVar = this.e;
        int size2 = u2aVar.d.size();
        int size3 = u2aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // ie9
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        CharSequence charSequence;
        long j;
        u2a u2aVar = this.e;
        ArrayList arrayList = u2aVar.d;
        ArrayList arrayList2 = u2aVar.e;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((hh5) view).setText(fg6.M0(2131749299, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        jh5 jh5Var = (jh5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : se2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = u2aVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int A1 = ul.A1(K, str);
                    if (A1 != -1) {
                        int length = str.length();
                        if (A1 == 0) {
                            length++;
                        } else {
                            A1++;
                        }
                        spannableStringBuilder.setSpan(new lr4(svb.q6, null), A1, length + A1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = jh5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            jh5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                vx5 vx5Var = this.n;
                qm6 qm6Var = vx5Var.J1;
                if (qm6Var == null || qm6Var.h(j) < 0) {
                    jh5Var.c(vx5Var.V1.h(j) >= 0, j2 == j);
                    jh5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    jh5Var.c(true, j2 == j);
                    jh5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = jh5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        jh5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new jh5(context, 1, 0, false);
        } else if (i == 2) {
            view = new vb((byte) 18, context, this);
        } else if (i != 4) {
            hh5 hh5Var = new hh5(context);
            qwb.h(svb.e7, null, hh5Var);
            Drawable drawable = hh5Var.getResources().getDrawable(R.drawable.shadowdown);
            hh5Var.a = drawable;
            qwb.x(hh5Var, drawable, svb.Oi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(hh5Var.getContext());
            hh5Var.b = textView;
            gu2.s(textView, 1, 14.0f);
            qwb.X(textView, svb.Pi, null);
            textView.setGravity((fg6.a0 ? 5 : 3) | 16);
            hh5Var.addView(textView, n0f.d(-1, -1.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = hh5Var;
        } else {
            view = new View(context);
        }
        return new md9(view);
    }
}
