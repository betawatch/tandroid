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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t24 extends t99 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ t34 G;
    public final o24 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public s24 y;

    public t24(t34 t34Var, Context context) {
        this.G = t34Var;
        o24 o24Var = new o24(context, t34Var.d1, new q92(this, (byte) 25), new ks3(this, (byte) 6), t34Var.a2);
        this.c = o24Var;
        o24Var.setPadding(hm.L(10.0f), 0, hm.L(10.0f), hm.L(5.0f));
        o24Var.setClipToPadding(false);
        o24Var.g3.r = false;
        o24Var.setNestedScrollingEnabled(false);
        o24Var.setDrawSelection(false);
        o24Var.setOnTouchListener(new p24(this, (byte) 0));
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        t34 t34Var = this.G;
        g24 g24Var = t34Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            aa9 adapter = g24Var.getAdapter();
            d24 d24Var = t34Var.S;
            if (adapter != d24Var) {
                g24Var.setAdapter(d24Var);
                this.E = false;
            }
            this.d = 0L;
            t34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        s24 s24Var = this.y;
        if (s24Var != null) {
            hm.r(s24Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        t34Var.W.d(true);
        s24 s24Var2 = new s24(this);
        this.y = s24Var2;
        hm.d3(s24Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        t34 t34Var = this.G;
        String[] strArr = t34Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        iu6.d0(t34Var.d1).c2(true, str, str2, new kv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // aa9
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
    @Override // aa9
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

    @Override // aa9
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            q6b q6bVar = (q6b) view;
            if (this.d != 0) {
                q6bVar.a(0, nd6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                q6bVar.a(0, nd6.M0(2131744500, null));
                return;
            } else {
                q6bVar.a(0, nd6.M0(2131744499, null));
                return;
            }
        }
        c34 c34Var = (c34) view;
        c34Var.a = i;
        c34Var.e = null;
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
                str = i4 < arrayList2.size() ? ((eu6) arrayList2.get(i4)).a : ((eu6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                c34Var.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
            } else {
                c34Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                c34Var.a(null, z);
                if (c34Var.getSpan() == null || c34Var.getSpan().document != document) {
                    c34Var.setSpan(new hn(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                c34Var.a(null, z);
                if (c34Var.getSpan() == null || c34Var.getSpan().getDocumentId() != l.longValue()) {
                    c34Var.setSpan(new hn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                c34Var.a(uw3.f(str3), z);
                c34Var.setSpan(null);
            } else {
                c34Var.a(null, z);
                c34Var.setSpan(null);
            }
            c34Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        c34Var.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
        if (document == null) {
        }
        c34Var.setTag(str4);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        t34 t34Var = this.G;
        wqb wqbVar = t34Var.a2;
        if (i == 0) {
            view = new c34(t34Var.getContext());
        } else if (i == 1) {
            View view2 = new View(t34Var.getContext());
            view2.setLayoutParams(new ja9(-1, t34Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new q6b(t34Var.getContext(), true, false, t34Var.a2, t34Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams ja9Var = new ja9(-1, hm.L(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(ja9Var);
            view = view3;
        } else if (i != 5) {
            zd zdVar = new zd((byte) 18, t34Var.getContext(), this);
            TextView textView = new TextView(t34Var.getContext());
            te4.u(16.0f, 2131747912, 1, textView, null);
            int i2 = brb.Df;
            asb.X(textView, i2, wqbVar);
            zdVar.addView(textView, dve.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(t34Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            asb.s(imageView, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
            zdVar.addView(imageView, dve.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            zdVar.setLayoutParams(new ja9(-1, -2));
            view = zdVar;
        } else {
            View view4 = new View(t34Var.getContext());
            view4.setLayoutParams(new ja9(-1, hm.L(68.0f)));
            view = view4;
        }
        return new e99(view);
    }
}
