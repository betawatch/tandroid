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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g66 extends to9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final wda e;
    public int f;
    public Runnable h;
    public final /* synthetic */ k66 n;

    public g66(k66 k66Var) {
        this.n = k66Var;
        wda wdaVar = new wda(false);
        this.e = wdaVar;
        wdaVar.a = new g75((Object) this, (byte) 18);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 1;
    }

    @Override // zo9
    public final int b() {
        int size = this.c.size();
        wda wdaVar = this.e;
        int size2 = wdaVar.d.size();
        int size3 = wdaVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // zo9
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        CharSequence charSequence;
        long j;
        wda wdaVar = this.e;
        ArrayList arrayList = wdaVar.d;
        ArrayList arrayList2 = wdaVar.e;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((kp5) view).setText(xo6.M0(2131749191, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        mp5 mp5Var = (mp5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : hh2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = wdaVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int C1 = cn.C1(K, str);
                    if (C1 != -1) {
                        int length = str.length();
                        if (C1 == 0) {
                            length++;
                        } else {
                            C1++;
                        }
                        spannableStringBuilder.setSpan(new fx4(l8c.k6, null), C1, length + C1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = mp5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            mp5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                k66 k66Var = this.n;
                mv6 mv6Var = k66Var.M1;
                if (mv6Var == null || mv6Var.h(j) < 0) {
                    mp5Var.c(k66Var.Y1.h(j) >= 0, j2 == j);
                    mp5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    mp5Var.c(true, j2 == j);
                    mp5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = mp5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        mp5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new mp5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            kp5 kp5Var = new kp5(context);
            n9c.h(l8c.Y6, null, kp5Var);
            Drawable drawable = kp5Var.getResources().getDrawable(R.drawable.shadowdown);
            kp5Var.a = drawable;
            n9c.x(kp5Var, drawable, l8c.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(kp5Var.getContext());
            kp5Var.b = textView;
            ax2.t(textView, 1, 14.0f);
            n9c.X(textView, l8c.Ji, null);
            textView.setGravity((xo6.a0 ? 5 : 3) | 16);
            kp5Var.addView(textView, mgf.d(-1, -1.0f, (xo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = kp5Var;
        } else {
            view = new View(context);
        }
        return new eo9(view);
    }
}
