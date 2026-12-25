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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d66 extends tn9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final wca e;
    public int f;
    public Runnable h;
    public final /* synthetic */ h66 n;

    public d66(h66 h66Var) {
        this.n = h66Var;
        wca wcaVar = new wca(false);
        this.e = wcaVar;
        wcaVar.a = new w55((Object) this, (byte) 19);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 1;
    }

    @Override // zn9
    public final int b() {
        int size = this.c.size();
        wca wcaVar = this.e;
        int size2 = wcaVar.d.size();
        int size3 = wcaVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // zn9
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        CharSequence charSequence;
        long j;
        wca wcaVar = this.e;
        ArrayList arrayList = wcaVar.d;
        ArrayList arrayList2 = wcaVar.e;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((gp5) view).setText(uo6.M0(2131749194, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        ip5 ip5Var = (ip5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : fh2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = wcaVar.c;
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
                        spannableStringBuilder.setSpan(new dx4(d7c.k6, null), C1, length + C1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = ip5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            ip5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                h66 h66Var = this.n;
                jv6 jv6Var = h66Var.M1;
                if (jv6Var == null || jv6Var.h(j) < 0) {
                    ip5Var.c(h66Var.Y1.h(j) >= 0, j2 == j);
                    ip5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    ip5Var.c(true, j2 == j);
                    ip5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = ip5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        ip5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new ip5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            gp5 gp5Var = new gp5(context);
            f8c.h(d7c.Y6, null, gp5Var);
            Drawable drawable = gp5Var.getResources().getDrawable(R.drawable.shadowdown);
            gp5Var.a = drawable;
            f8c.x(gp5Var, drawable, d7c.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(gp5Var.getContext());
            gp5Var.b = textView;
            yw2.t(textView, 1, 14.0f);
            f8c.X(textView, d7c.Ji, null);
            textView.setGravity((uo6.a0 ? 5 : 3) | 16);
            gp5Var.addView(textView, eff.d(-1, -1.0f, (uo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = gp5Var;
        } else {
            view = new View(context);
        }
        return new en9(view);
    }
}
