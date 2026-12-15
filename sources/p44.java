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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p44 extends fg9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ p54 G;
    public final k44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public o44 y;

    public p44(p54 p54Var, Context context) {
        this.G = p54Var;
        k44 k44Var = new k44(context, p54Var.d1, new la2(this, (byte) 25), new hx3(this, (byte) 4), p54Var.a2);
        this.c = k44Var;
        k44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        k44Var.setClipToPadding(false);
        k44Var.h3.r = false;
        k44Var.setNestedScrollingEnabled(false);
        k44Var.setDrawSelection(false);
        k44Var.setOnTouchListener(new l44(this, (byte) 0));
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        p54 p54Var = this.G;
        c44 c44Var = p54Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            lg9 adapter = c44Var.getAdapter();
            z34 z34Var = p54Var.S;
            if (adapter != z34Var) {
                c44Var.setAdapter(z34Var);
                this.E = false;
            }
            this.d = 0L;
            p54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        o44 o44Var = this.y;
        if (o44Var != null) {
            bm.r(o44Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        p54Var.W.d(true);
        o44 o44Var2 = new o44(this);
        this.y = o44Var2;
        bm.g3(o44Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        p54 p54Var = this.G;
        String[] strArr = p54Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        sy6.d0(p54Var.d1).c2(true, str, str2, new tv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // lg9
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
    @Override // lg9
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

    @Override // lg9
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            udb udbVar = (udb) view;
            if (this.d != 0) {
                udbVar.a(0, ki6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                udbVar.a(0, ki6.M0(2131744435, null));
                return;
            } else {
                udbVar.a(0, ki6.M0(2131744434, null));
                return;
            }
        }
        y44 y44Var = (y44) view;
        y44Var.a = i;
        y44Var.e = null;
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
                str = i4 < arrayList2.size() ? ((oy6) arrayList2.get(i4)).a : ((oy6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                y44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            } else {
                y44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                y44Var.a(null, z);
                if (y44Var.getSpan() == null || y44Var.getSpan().document != document) {
                    y44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                y44Var.a(null, z);
                if (y44Var.getSpan() == null || y44Var.getSpan().getDocumentId() != l.longValue()) {
                    y44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                y44Var.a(ry3.f(str3), z);
                y44Var.setSpan(null);
            } else {
                y44Var.a(null, z);
                y44Var.setSpan(null);
            }
            y44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        y44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        if (document == null) {
        }
        y44Var.setTag(str4);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        p54 p54Var = this.G;
        cyb cybVar = p54Var.a2;
        if (i == 0) {
            view = new y44(p54Var.getContext());
        } else if (i == 1) {
            View view2 = new View(p54Var.getContext());
            view2.setLayoutParams(new tg9(-1, p54Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new udb(p54Var.getContext(), true, false, p54Var.a2, p54Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams tg9Var = new tg9(-1, bm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(tg9Var);
            view = view3;
        } else if (i != 5) {
            kd kdVar = new kd((byte) 18, p54Var.getContext(), this);
            TextView textView = new TextView(p54Var.getContext());
            jo4.u(16.0f, 2131747859, 1, textView, null);
            int i2 = gyb.xf;
            izb.X(textView, i2, cybVar);
            kdVar.addView(textView, l3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(p54Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            izb.s(imageView, i2, cybVar, PorterDuff.Mode.MULTIPLY);
            kdVar.addView(imageView, l3f.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            kdVar.setLayoutParams(new tg9(-1, -2));
            view = kdVar;
        } else {
            View view4 = new View(p54Var.getContext());
            view4.setLayoutParams(new tg9(-1, bm.M(68.0f)));
            view = view4;
        }
        return new qf9(view);
    }
}
