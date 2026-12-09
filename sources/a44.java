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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a44 extends gf9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ a54 G;
    public final v34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public z34 y;

    public a44(a54 a54Var, Context context) {
        this.G = a54Var;
        v34 v34Var = new v34(context, a54Var.d1, new ka2(this, (byte) 25), new nw3(this, (byte) 5), a54Var.a2);
        this.c = v34Var;
        v34Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        v34Var.setClipToPadding(false);
        v34Var.h3.r = false;
        v34Var.setNestedScrollingEnabled(false);
        v34Var.setDrawSelection(false);
        v34Var.setOnTouchListener(new w34(this, (byte) 0));
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        a54 a54Var = this.G;
        n34 n34Var = a54Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            mf9 adapter = n34Var.getAdapter();
            k34 k34Var = a54Var.S;
            if (adapter != k34Var) {
                n34Var.setAdapter(k34Var);
                this.E = false;
            }
            this.d = 0L;
            a54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        z34 z34Var = this.y;
        if (z34Var != null) {
            bm.r(z34Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        a54Var.W.d(true);
        z34 z34Var2 = new z34(this);
        this.y = z34Var2;
        bm.g3(z34Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        a54 a54Var = this.G;
        String[] strArr = a54Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        dy6.d0(a54Var.d1).c2(true, str, str2, new tv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // mf9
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
    @Override // mf9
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

    @Override // mf9
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            fcb fcbVar = (fcb) view;
            if (this.d != 0) {
                fcbVar.a(0, kh6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                fcbVar.a(0, kh6.M0(2131744465, null));
                return;
            } else {
                fcbVar.a(0, kh6.M0(2131744464, null));
                return;
            }
        }
        j44 j44Var = (j44) view;
        j44Var.a = i;
        j44Var.e = null;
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
                str = i4 < arrayList2.size() ? ((zx6) arrayList2.get(i4)).a : ((zx6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                j44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            } else {
                j44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                j44Var.a(null, z);
                if (j44Var.getSpan() == null || j44Var.getSpan().document != document) {
                    j44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                j44Var.a(null, z);
                if (j44Var.getSpan() == null || j44Var.getSpan().getDocumentId() != l.longValue()) {
                    j44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                j44Var.a(dy3.f(str3), z);
                j44Var.setSpan(null);
            } else {
                j44Var.a(null, z);
                j44Var.setSpan(null);
            }
            j44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        j44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        if (document == null) {
        }
        j44Var.setTag(str4);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        a54 a54Var = this.G;
        iwb iwbVar = a54Var.a2;
        if (i == 0) {
            view = new j44(a54Var.getContext());
        } else if (i == 1) {
            View view2 = new View(a54Var.getContext());
            view2.setLayoutParams(new uf9(-1, a54Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new fcb(a54Var.getContext(), true, false, a54Var.a2, a54Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams uf9Var = new uf9(-1, bm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(uf9Var);
            view = view3;
        } else if (i != 5) {
            kd kdVar = new kd((byte) 18, a54Var.getContext(), this);
            TextView textView = new TextView(a54Var.getContext());
            bh4.u(16.0f, 2131747883, 1, textView, null);
            int i2 = nwb.Df;
            lxb.X(textView, i2, iwbVar);
            kdVar.addView(textView, k1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(a54Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
            kdVar.addView(imageView, k1f.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            kdVar.setLayoutParams(new uf9(-1, -2));
            view = kdVar;
        } else {
            View view4 = new View(a54Var.getContext());
            view4.setLayoutParams(new uf9(-1, bm.M(68.0f)));
            view = view4;
        }
        return new re9(view);
    }
}
