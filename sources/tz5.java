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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tz5 extends dg9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final q4a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ xz5 n;

    public tz5(xz5 xz5Var) {
        this.n = xz5Var;
        q4a q4aVar = new q4a(false);
        this.e = q4aVar;
        q4aVar.a = new a65((Object) this, (byte) 15);
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 1;
    }

    @Override // jg9
    public final int b() {
        int size = this.c.size();
        q4a q4aVar = this.e;
        int size2 = q4aVar.d.size();
        int size3 = q4aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // jg9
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
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        CharSequence charSequence;
        long j;
        q4a q4aVar = this.e;
        ArrayList arrayList = q4aVar.d;
        ArrayList arrayList2 = q4aVar.e;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((ij5) view).setText(ii6.M0(2131749273, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        kj5 kj5Var = (kj5) view;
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
                String str = q4aVar.c;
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
                        spannableStringBuilder.setSpan(new fs4(eyb.k6, null), B1, length + B1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = kj5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            kj5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                xz5 xz5Var = this.n;
                uo6 uo6Var = xz5Var.J1;
                if (uo6Var == null || uo6Var.h(j) < 0) {
                    kj5Var.c(xz5Var.V1.h(j) >= 0, j2 == j);
                    kj5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    kj5Var.c(true, j2 == j);
                    kj5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = kj5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        kj5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new kj5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            ij5 ij5Var = new ij5(context);
            gzb.h(eyb.Y6, null, ij5Var);
            Drawable drawable = ij5Var.getResources().getDrawable(R.drawable.shadowdown);
            ij5Var.a = drawable;
            gzb.x(ij5Var, drawable, eyb.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(ij5Var.getContext());
            ij5Var.b = textView;
            zu2.r(textView, 1, 14.0f);
            gzb.X(textView, eyb.Ji, null);
            textView.setGravity((ii6.a0 ? 5 : 3) | 16);
            ij5Var.addView(textView, j3f.d(-1, -1.0f, (ii6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = ij5Var;
        } else {
            view = new View(context);
        }
        return new of9(view);
    }
}
