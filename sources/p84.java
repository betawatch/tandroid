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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p84 extends to9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ p94 J;
    public final k84 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public o84 y;

    public p84(p94 p94Var, Context context) {
        this.J = p94Var;
        k84 k84Var = new k84(context, p94Var.g1, new pc2(this, (byte) 25), new ay3(this, (byte) 6), p94Var.d2);
        this.c = k84Var;
        k84Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), cn.M(5.0f));
        k84Var.setClipToPadding(false);
        k84Var.j3.r = false;
        k84Var.setNestedScrollingEnabled(false);
        k84Var.setDrawSelection(false);
        k84Var.setOnTouchListener(new l84(this, (byte) 0));
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        p94 p94Var = this.J;
        c84 c84Var = p94Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            zo9 adapter = c84Var.getAdapter();
            a84 a84Var = p94Var.V;
            if (adapter != a84Var) {
                c84Var.setAdapter(a84Var);
                this.H = false;
            }
            this.d = 0L;
            p94Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        o84 o84Var = this.y;
        if (o84Var != null) {
            cn.r(o84Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        p94Var.c0.d(true);
        o84 o84Var2 = new o84(this);
        this.y = o84Var2;
        cn.h3(o84Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        p94 p94Var = this.J;
        String[] strArr = p94Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        x57.e0(p94Var.g1).d2(true, str, str2, new gx0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // zo9
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.H) {
            return this.J.getRecentEmoji().size() + 1;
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
    @Override // zo9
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
            if (i == 1 && this.H && arrayList3.isEmpty() && arrayList2.isEmpty() && arrayList.isEmpty()) {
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

    @Override // zo9
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            knb knbVar = (knb) view;
            if (this.d != 0) {
                knbVar.a(0, xo6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                knbVar.a(0, xo6.M0(2131744325, null));
                return;
            } else {
                knbVar.a(0, xo6.M0(2131744324, null));
                return;
            }
        }
        y84 y84Var = (y84) view;
        y84Var.a = i;
        y84Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        p94 p94Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = p94Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((t57) arrayList2.get(i4)).a : ((t57) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                y84Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
            } else {
                y84Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                y84Var.a(null, z);
                if (y84Var.getSpan() == null || y84Var.getSpan().document != document) {
                    y84Var.b(new co(document, (Paint.FontMetricsInt) null), p94Var.c);
                }
            } else if (l != null) {
                y84Var.a(null, z);
                if (y84Var.getSpan() == null || y84Var.getSpan().getDocumentId() != l.longValue()) {
                    y84Var.b(new co(l.longValue(), (Paint.FontMetricsInt) null), p94Var.c);
                }
            } else if (str3 != null) {
                y84Var.a(u24.f(str3), z);
                y84Var.b(null, p94Var.c);
            } else {
                y84Var.a(null, z);
                y84Var.b(null, p94Var.c);
            }
            y84Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        y84Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        if (document == null) {
        }
        y84Var.setTag(str4);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        p94 p94Var = this.J;
        h8c h8cVar = p94Var.d2;
        if (i == 0) {
            view = new y84(p94Var.getContext());
        } else if (i == 1) {
            View view2 = new View(p94Var.getContext());
            view2.setLayoutParams(new hp9(-1, p94Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new knb(p94Var.getContext(), true, false, p94Var.d2, p94Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams hp9Var = new hp9(-1, cn.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(hp9Var);
            view = view3;
        } else if (i != 5) {
            me meVar = new me((byte) 18, p94Var.getContext(), this);
            TextView textView = new TextView(p94Var.getContext());
            rl4.u(16.0f, 2131747779, 1, textView, null);
            int i2 = l8c.xf;
            n9c.X(textView, i2, h8cVar);
            meVar.addView(textView, mgf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(p94Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
            meVar.addView(imageView, mgf.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            meVar.setLayoutParams(new hp9(-1, -2));
            view = meVar;
        } else {
            View view4 = new View(p94Var.getContext());
            view4.setLayoutParams(new hp9(-1, cn.M(68.0f)));
            view = view4;
        }
        return new eo9(view);
    }
}
