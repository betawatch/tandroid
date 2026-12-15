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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sz5 extends cg9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final p4a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ wz5 n;

    public sz5(wz5 wz5Var) {
        this.n = wz5Var;
        p4a p4aVar = new p4a(false);
        this.e = p4aVar;
        p4aVar.a = new z55((Object) this, (byte) 15);
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 1;
    }

    @Override // ig9
    public final int b() {
        int size = this.c.size();
        p4a p4aVar = this.e;
        int size2 = p4aVar.d.size();
        int size3 = p4aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // ig9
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        CharSequence charSequence;
        long j;
        p4a p4aVar = this.e;
        ArrayList arrayList = p4aVar.d;
        ArrayList arrayList2 = p4aVar.e;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((hj5) view).setText(hi6.M0(2131749273, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        jj5 jj5Var = (jj5) view;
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
                String str = p4aVar.c;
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
                        spannableStringBuilder.setSpan(new es4(cyb.k6, null), B1, length + B1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = jj5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            jj5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                wz5 wz5Var = this.n;
                to6 to6Var = wz5Var.J1;
                if (to6Var == null || to6Var.h(j) < 0) {
                    jj5Var.c(wz5Var.V1.h(j) >= 0, j2 == j);
                    jj5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    jj5Var.c(true, j2 == j);
                    jj5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = jj5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        jj5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new jj5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            hj5 hj5Var = new hj5(context);
            ezb.h(cyb.Y6, null, hj5Var);
            Drawable drawable = hj5Var.getResources().getDrawable(R.drawable.shadowdown);
            hj5Var.a = drawable;
            ezb.x(hj5Var, drawable, cyb.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(hj5Var.getContext());
            hj5Var.b = textView;
            zu2.r(textView, 1, 14.0f);
            ezb.X(textView, cyb.Ji, null);
            textView.setGravity((hi6.a0 ? 5 : 3) | 16);
            hj5Var.addView(textView, h3f.d(-1, -1.0f, (hi6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = hj5Var;
        } else {
            view = new View(context);
        }
        return new nf9(view);
    }
}
