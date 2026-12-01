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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jw5 extends sb9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final l0a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ nw5 n;

    public jw5(nw5 nw5Var) {
        this.n = nw5Var;
        l0a l0aVar = new l0a(false);
        this.e = l0aVar;
        l0aVar.a = new u25((Object) this, (byte) 15);
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 1;
    }

    @Override // bc9
    public final int b() {
        int size = this.c.size();
        l0a l0aVar = this.e;
        int size2 = l0aVar.d.size();
        int size3 = l0aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // bc9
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        CharSequence charSequence;
        long j;
        l0a l0aVar = this.e;
        ArrayList arrayList = l0aVar.d;
        ArrayList arrayList2 = l0aVar.e;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((zf5) view).setText(ve6.M0(2131749298, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        bg5 bg5Var = (bg5) view;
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
                String str = l0aVar.c;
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
                        spannableStringBuilder.setSpan(new hq4(ctb.q6, null), z1, length + z1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = bg5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            bg5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                nw5 nw5Var = this.n;
                gl6 gl6Var = nw5Var.J1;
                if (gl6Var == null || gl6Var.h(j) < 0) {
                    bg5Var.c(nw5Var.V1.h(j) >= 0, j2 == j);
                    bg5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    bg5Var.c(true, j2 == j);
                    bg5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = bg5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        bg5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new bg5(context, 1, 0, false);
        } else if (i == 2) {
            view = new sb((byte) 18, context, this);
        } else if (i != 4) {
            zf5 zf5Var = new zf5(context);
            aub.h(ctb.e7, null, zf5Var);
            Drawable drawable = zf5Var.getResources().getDrawable(R.drawable.shadowdown);
            zf5Var.a = drawable;
            aub.x(zf5Var, drawable, ctb.Qi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(zf5Var.getContext());
            zf5Var.b = textView;
            et2.s(textView, 1, 14.0f);
            aub.X(textView, ctb.Ri, null);
            textView.setGravity((ve6.a0 ? 5 : 3) | 16);
            zf5Var.addView(textView, uxe.d(-1, -1.0f, (ve6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = zf5Var;
        } else {
            view = new View(context);
        }
        return new db9(view);
    }
}
