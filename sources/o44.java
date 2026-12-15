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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class o44 extends cg9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ o54 G;
    public final j44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public n44 y;

    public o44(o54 o54Var, Context context) {
        this.G = o54Var;
        j44 j44Var = new j44(context, o54Var.d1, new la2(this, (byte) 25), new gx3(this, (byte) 4), o54Var.a2);
        this.c = j44Var;
        j44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        j44Var.setClipToPadding(false);
        j44Var.h3.r = false;
        j44Var.setNestedScrollingEnabled(false);
        j44Var.setDrawSelection(false);
        j44Var.setOnTouchListener(new k44(this, (byte) 0));
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        o54 o54Var = this.G;
        b44 b44Var = o54Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            ig9 adapter = b44Var.getAdapter();
            y34 y34Var = o54Var.S;
            if (adapter != y34Var) {
                b44Var.setAdapter(y34Var);
                this.E = false;
            }
            this.d = 0L;
            o54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        n44 n44Var = this.y;
        if (n44Var != null) {
            bm.r(n44Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        o54Var.W.d(true);
        n44 n44Var2 = new n44(this);
        this.y = n44Var2;
        bm.g3(n44Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        o54 o54Var = this.G;
        String[] strArr = o54Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        py6.d0(o54Var.d1).c2(true, str, str2, new tv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // ig9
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
    @Override // ig9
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

    @Override // ig9
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            rdb rdbVar = (rdb) view;
            if (this.d != 0) {
                rdbVar.a(0, hi6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                rdbVar.a(0, hi6.M0(2131744435, null));
                return;
            } else {
                rdbVar.a(0, hi6.M0(2131744434, null));
                return;
            }
        }
        x44 x44Var = (x44) view;
        x44Var.a = i;
        x44Var.e = null;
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
                str = i4 < arrayList2.size() ? ((ly6) arrayList2.get(i4)).a : ((ly6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                x44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            } else {
                x44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                x44Var.a(null, z);
                if (x44Var.getSpan() == null || x44Var.getSpan().document != document) {
                    x44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                x44Var.a(null, z);
                if (x44Var.getSpan() == null || x44Var.getSpan().getDocumentId() != l.longValue()) {
                    x44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                x44Var.a(qy3.f(str3), z);
                x44Var.setSpan(null);
            } else {
                x44Var.a(null, z);
                x44Var.setSpan(null);
            }
            x44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        x44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        if (document == null) {
        }
        x44Var.setTag(str4);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        o54 o54Var = this.G;
        yxb yxbVar = o54Var.a2;
        if (i == 0) {
            view = new x44(o54Var.getContext());
        } else if (i == 1) {
            View view2 = new View(o54Var.getContext());
            view2.setLayoutParams(new qg9(-1, o54Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new rdb(o54Var.getContext(), true, false, o54Var.a2, o54Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams qg9Var = new qg9(-1, bm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(qg9Var);
            view = view3;
        } else if (i != 5) {
            kd kdVar = new kd((byte) 18, o54Var.getContext(), this);
            TextView textView = new TextView(o54Var.getContext());
            io4.u(16.0f, 2131747859, 1, textView, null);
            int i2 = cyb.xf;
            ezb.X(textView, i2, yxbVar);
            kdVar.addView(textView, h3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(o54Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            ezb.s(imageView, i2, yxbVar, PorterDuff.Mode.MULTIPLY);
            kdVar.addView(imageView, h3f.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            kdVar.setLayoutParams(new qg9(-1, -2));
            view = kdVar;
        } else {
            View view4 = new View(o54Var.getContext());
            view4.setLayoutParams(new qg9(-1, bm.M(68.0f)));
            view = view4;
        }
        return new nf9(view);
    }
}
