// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class n44 extends ai9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ n54 G;
    public final i44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public m44 y;

    public n44(n54 n54Var, Context context) {
        this.G = n54Var;
        i44 i44Var = new i44(context, n54Var.d1, new ka2(this, (byte) 25), new dx3(this, (byte) 5), n54Var.a2);
        this.c = i44Var;
        i44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        i44Var.setClipToPadding(false);
        i44Var.g3.r = false;
        i44Var.setNestedScrollingEnabled(false);
        i44Var.setDrawSelection(false);
        i44Var.setOnTouchListener(new j44(this, (byte) 0));
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        n54 n54Var = this.G;
        a44 a44Var = n54Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            gi9 adapter = a44Var.getAdapter();
            y34 y34Var = n54Var.S;
            if (adapter != y34Var) {
                a44Var.setAdapter(y34Var);
                this.E = false;
            }
            this.d = 0L;
            n54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        m44 m44Var = this.y;
        if (m44Var != null) {
            bm.r(m44Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        n54Var.W.d(true);
        m44 m44Var2 = new m44(this);
        this.y = m44Var2;
        bm.h3(m44Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        n54 n54Var = this.G;
        String[] strArr = n54Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        uz6.e0(n54Var.d1).d2(true, str, str2, new pv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // gi9
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.E) {
            return this.G.getRecentEmoji().size() + 1;
        }
        int i = 2;
        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
            return 2;
        }
        if (!arrayList2.isEmpty()) {
            i = 3;
        } else if (arrayList.isEmpty()) {
            i = 1;
        }
        int size = arrayList.size() + i;
        if (arrayList3.isEmpty()) {
            return size;
        }
        return arrayList3.size() + size + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
    
        if (r7 == 2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004f, code lost:
    
        if (r7 == 1) goto L44;
     */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2 = 2;
        if (this.d != 0) {
            if (i != 0) {
                if (i == 1) {
                    return 4;
                }
                if (i != 2) {
                    return i == b() - 1 ? 5 : 0;
                }
                return 3;
            }
            return 1;
        }
        if (i != 0) {
            ArrayList arrayList = this.s;
            ArrayList arrayList2 = this.r;
            ArrayList arrayList3 = this.h;
            if (i == 1 && this.E && arrayList3.isEmpty() && arrayList2.isEmpty() && arrayList.isEmpty()) {
                return 2;
            }
            if (arrayList.isEmpty()) {
                if (!arrayList3.isEmpty()) {
                }
                if (arrayList2.isEmpty()) {
                    return 0;
                }
                if (!arrayList.isEmpty()) {
                    i2 = 3;
                } else if (arrayList3.isEmpty()) {
                    i2 = 1;
                }
                if (i != arrayList3.size() + i2) {
                    return 0;
                }
            } else if (i == 1) {
                return 4;
            }
            return 3;
        }
        return 1;
    }

    @Override // gi9
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            pfb pfbVar = (pfb) view;
            if (this.d != 0) {
                pfbVar.a(0, wi6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                pfbVar.a(0, wi6.M0(2131744356, null));
                return;
            } else {
                pfbVar.a(0, wi6.M0(2131744355, null));
                return;
            }
        }
        w44 w44Var = (w44) view;
        w44Var.a = i;
        w44Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        n54 n54Var = this.G;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.E) {
                str = n54Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((qz6) arrayList2.get(i4)).a : ((qz6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
                str2 = str;
                z = false;
            }
            document = null;
        }
        if (str != null && str.startsWith("animated_")) {
            try {
                l = Long.valueOf(Long.parseLong(str.substring(9)));
                str4 = null;
                str3 = null;
            } catch (Exception unused) {
            }
            if (document == null || l != null) {
                w44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            } else {
                w44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                w44Var.a(null, z);
                if (w44Var.getSpan() == null || w44Var.getSpan().document != document) {
                    w44Var.b(new bn(document, (Paint.FontMetricsInt) null), n54Var.c);
                }
            } else if (l != null) {
                w44Var.a(null, z);
                if (w44Var.getSpan() == null || w44Var.getSpan().getDocumentId() != l.longValue()) {
                    w44Var.b(new bn(l.longValue(), (Paint.FontMetricsInt) null), n54Var.c);
                }
            } else if (str3 != null) {
                w44Var.a(sy3.f(str3), z);
                w44Var.b(null, n54Var.c);
            } else {
                w44Var.a(null, z);
                w44Var.b(null, n54Var.c);
            }
            w44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        w44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        if (document == null) {
        }
        w44Var.setTag(str4);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        n54 n54Var = this.G;
        k0c k0cVar = n54Var.a2;
        if (i == 0) {
            view = new w44(n54Var.getContext());
        } else if (i == 1) {
            View view2 = new View(n54Var.getContext());
            view2.setLayoutParams(new oi9(-1, n54Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new pfb(n54Var.getContext(), true, false, n54Var.a2, n54Var.i2);
        } else if (i == 4) {
            ViewGroup.LayoutParams oi9Var = new oi9(-1, bm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(oi9Var);
            view = view3;
        } else if (i != 5) {
            kd kdVar = new kd((byte) 18, n54Var.getContext(), this);
            TextView textView = new TextView(n54Var.getContext());
            ho4.u(16.0f, 2131747810, 1, textView, null);
            int i2 = p0c.xf;
            r1c.X(textView, i2, k0cVar);
            kdVar.addView(textView, o6f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(n54Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
            kdVar.addView(imageView, o6f.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            kdVar.setLayoutParams(new oi9(-1, -2));
            view = kdVar;
        } else {
            View view4 = new View(n54Var.getContext());
            view4.setLayoutParams(new oi9(-1, bm.M(68.0f)));
            view = view4;
        }
        return new lh9(view);
    }
}
