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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a24 extends qa9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ a34 G;
    public final v14 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public z14 y;

    public a24(a34 a34Var, Context context) {
        this.G = a34Var;
        v14 v14Var = new v14(context, a34Var.d1, new u82(this, (byte) 25), new yu3(this, (byte) 3), a34Var.a2);
        this.c = v14Var;
        v14Var.setPadding(hl.M(10.0f), 0, hl.M(10.0f), hl.M(5.0f));
        v14Var.setClipToPadding(false);
        v14Var.g3.r = false;
        v14Var.setNestedScrollingEnabled(false);
        v14Var.setDrawSelection(false);
        v14Var.setOnTouchListener(new w14(this, (byte) 0));
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        a34 a34Var = this.G;
        n14 n14Var = a34Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            xa9 adapter = n14Var.getAdapter();
            k14 k14Var = a34Var.S;
            if (adapter != k14Var) {
                n14Var.setAdapter(k14Var);
                this.E = false;
            }
            this.d = 0L;
            a34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        z14 z14Var = this.y;
        if (z14Var != null) {
            hl.r(z14Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        a34Var.W.d(true);
        z14 z14Var2 = new z14(this);
        this.y = z14Var2;
        hl.e3(z14Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        a34 a34Var = this.G;
        String[] strArr = a34Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        qu6.d0(a34Var.d1).c2(true, str, str2, new ku0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // xa9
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
    @Override // xa9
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

    @Override // xa9
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            p7b p7bVar = (p7b) view;
            if (this.d != 0) {
                p7bVar.a(0, xd6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                p7bVar.a(0, xd6.M0(2131744524, null));
                return;
            } else {
                p7bVar.a(0, xd6.M0(2131744523, null));
                return;
            }
        }
        j24 j24Var = (j24) view;
        j24Var.a = i;
        j24Var.e = null;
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
                str = i4 < arrayList2.size() ? ((mu6) arrayList2.get(i4)).a : ((mu6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                j24Var.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
            } else {
                j24Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                j24Var.a(null, z);
                if (j24Var.getSpan() == null || j24Var.getSpan().document != document) {
                    j24Var.setSpan(new hm(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                j24Var.a(null, z);
                if (j24Var.getSpan() == null || j24Var.getSpan().getDocumentId() != l.longValue()) {
                    j24Var.setSpan(new hm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                j24Var.a(bw3.f(str3), z);
                j24Var.setSpan(null);
            } else {
                j24Var.a(null, z);
                j24Var.setSpan(null);
            }
            j24Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        j24Var.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
        if (document == null) {
        }
        j24Var.setTag(str4);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        a34 a34Var = this.G;
        trb trbVar = a34Var.a2;
        if (i == 0) {
            view = new j24(a34Var.getContext());
        } else if (i == 1) {
            View view2 = new View(a34Var.getContext());
            view2.setLayoutParams(new gb9(-1, a34Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new p7b(a34Var.getContext(), true, false, a34Var.a2, a34Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams gb9Var = new gb9(-1, hl.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(gb9Var);
            view = view3;
        } else if (i != 5) {
            zc zcVar = new zc((byte) 18, a34Var.getContext(), this);
            TextView textView = new TextView(a34Var.getContext());
            se4.v(16.0f, 2131747936, 1, textView, null);
            int i2 = xrb.Df;
            vsb.X(textView, i2, trbVar);
            zcVar.addView(textView, rwe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(a34Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            vsb.s(imageView, i2, trbVar, PorterDuff.Mode.MULTIPLY);
            zcVar.addView(imageView, rwe.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            zcVar.setLayoutParams(new gb9(-1, -2));
            view = zcVar;
        } else {
            View view4 = new View(a34Var.getContext());
            view4.setLayoutParams(new gb9(-1, hl.M(68.0f)));
            view = view4;
        }
        return new ba9(view);
    }
}
