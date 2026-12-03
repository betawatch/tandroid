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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r34 extends kc9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ r44 G;
    public final m34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public q34 y;

    public r34(r44 r44Var, Context context) {
        this.G = r44Var;
        m34 m34Var = new m34(context, r44Var.d1, new ba2(this, (byte) 25), new iw3(this, (byte) 4), r44Var.a2);
        this.c = m34Var;
        m34Var.setPadding(ol.M(10.0f), 0, ol.M(10.0f), ol.M(5.0f));
        m34Var.setClipToPadding(false);
        m34Var.g3.r = false;
        m34Var.setNestedScrollingEnabled(false);
        m34Var.setDrawSelection(false);
        m34Var.setOnTouchListener(new n34(this, (byte) 0));
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        r44 r44Var = this.G;
        e34 e34Var = r44Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            rc9 adapter = e34Var.getAdapter();
            b34 b34Var = r44Var.S;
            if (adapter != b34Var) {
                e34Var.setAdapter(b34Var);
                this.E = false;
            }
            this.d = 0L;
            r44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        q34 q34Var = this.y;
        if (q34Var != null) {
            ol.r(q34Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        r44Var.W.d(true);
        q34 q34Var2 = new q34(this);
        this.y = q34Var2;
        ol.e3(q34Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        r44 r44Var = this.G;
        String[] strArr = r44Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        gw6.d0(r44Var.d1).c2(true, str, str2, new iv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // rc9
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
    @Override // rc9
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

    @Override // rc9
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = od9Var.f;
        View view = od9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            n9b n9bVar = (n9b) view;
            if (this.d != 0) {
                n9bVar.a(0, of6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                n9bVar.a(0, of6.M0(2131744518, null));
                return;
            } else {
                n9bVar.a(0, of6.M0(2131744517, null));
                return;
            }
        }
        a44 a44Var = (a44) view;
        a44Var.a = i;
        a44Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        if (this.d != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.E) {
                str = this.G.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((cw6) arrayList2.get(i4)).a : ((cw6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                a44Var.setPadding(ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
            } else {
                a44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                a44Var.a(null, z);
                if (a44Var.getSpan() == null || a44Var.getSpan().document != document) {
                    a44Var.setSpan(new om(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                a44Var.a(null, z);
                if (a44Var.getSpan() == null || a44Var.getSpan().getDocumentId() != l.longValue()) {
                    a44Var.setSpan(new om(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                a44Var.a(sx3.f(str3), z);
                a44Var.setSpan(null);
            } else {
                a44Var.a(null, z);
                a44Var.setSpan(null);
            }
            a44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        a44Var.setPadding(ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
        if (document == null) {
        }
        a44Var.setTag(str4);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        r44 r44Var = this.G;
        rtb rtbVar = r44Var.a2;
        if (i == 0) {
            view = new a44(r44Var.getContext());
        } else if (i == 1) {
            View view2 = new View(r44Var.getContext());
            view2.setLayoutParams(new ad9(-1, r44Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new n9b(r44Var.getContext(), true, false, r44Var.a2, r44Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams ad9Var = new ad9(-1, ol.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(ad9Var);
            view = view3;
        } else if (i != 5) {
            gd gdVar = new gd((byte) 18, r44Var.getContext(), this);
            TextView textView = new TextView(r44Var.getContext());
            ig4.u(16.0f, 2131747931, 1, textView, null);
            int i2 = wtb.Df;
            uub.X(textView, i2, rtbVar);
            gdVar.addView(textView, sye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(r44Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            uub.s(imageView, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
            gdVar.addView(imageView, sye.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            gdVar.setLayoutParams(new ad9(-1, -2));
            view = gdVar;
        } else {
            View view4 = new View(r44Var.getContext());
            view4.setLayoutParams(new ad9(-1, ol.M(68.0f)));
            view = view4;
        }
        return new vb9(view);
    }
}
