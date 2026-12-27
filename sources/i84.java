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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i84 extends on9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ i94 J;
    public final d84 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public h84 y;

    public i84(i94 i94Var, Context context) {
        this.J = i94Var;
        d84 d84Var = new d84(context, i94Var.g1, new gc2(this, (byte) 25), new tx3(this, (byte) 6), i94Var.d2);
        this.c = d84Var;
        d84Var.setPadding(an.M(10.0f), 0, an.M(10.0f), an.M(5.0f));
        d84Var.setClipToPadding(false);
        d84Var.j3.r = false;
        d84Var.setNestedScrollingEnabled(false);
        d84Var.setDrawSelection(false);
        d84Var.setOnTouchListener(new e84(this, (byte) 0));
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        i94 i94Var = this.J;
        v74 v74Var = i94Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            un9 adapter = v74Var.getAdapter();
            t74 t74Var = i94Var.V;
            if (adapter != t74Var) {
                v74Var.setAdapter(t74Var);
                this.H = false;
            }
            this.d = 0L;
            i94Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        h84 h84Var = this.y;
        if (h84Var != null) {
            an.r(h84Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        i94Var.c0.d(true);
        h84 h84Var2 = new h84(this);
        this.y = h84Var2;
        an.i3(h84Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        i94 i94Var = this.J;
        String[] strArr = i94Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        c57.e0(i94Var.g1).d2(true, str, str2, new bx0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // un9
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
    @Override // un9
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

    @Override // un9
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            emb embVar = (emb) view;
            if (this.d != 0) {
                embVar.a(0, oo6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                embVar.a(0, oo6.M0(2131744328, null));
                return;
            } else {
                embVar.a(0, oo6.M0(2131744327, null));
                return;
            }
        }
        r84 r84Var = (r84) view;
        r84Var.a = i;
        r84Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        i94 i94Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = i94Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((y47) arrayList2.get(i4)).a : ((y47) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                r84Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
            } else {
                r84Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                r84Var.a(null, z);
                if (r84Var.getSpan() == null || r84Var.getSpan().document != document) {
                    r84Var.b(new ao(document, (Paint.FontMetricsInt) null), i94Var.c);
                }
            } else if (l != null) {
                r84Var.a(null, z);
                if (r84Var.getSpan() == null || r84Var.getSpan().getDocumentId() != l.longValue()) {
                    r84Var.b(new ao(l.longValue(), (Paint.FontMetricsInt) null), i94Var.c);
                }
            } else if (str3 != null) {
                r84Var.a(o24.f(str3), z);
                r84Var.b(null, i94Var.c);
            } else {
                r84Var.a(null, z);
                r84Var.b(null, i94Var.c);
            }
            r84Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        r84Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        if (document == null) {
        }
        r84Var.setTag(str4);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        i94 i94Var = this.J;
        bqd bqdVar = i94Var.d2;
        if (i == 0) {
            view = new r84(i94Var.getContext());
        } else if (i == 1) {
            View view2 = new View(i94Var.getContext());
            view2.setLayoutParams(new co9(-1, i94Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new emb(i94Var.getContext(), true, false, i94Var.d2, i94Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams co9Var = new co9(-1, an.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(co9Var);
            view = view3;
        } else if (i != 5) {
            me meVar = new me((byte) 18, i94Var.getContext(), this);
            TextView textView = new TextView(i94Var.getContext());
            jl4.u(16.0f, 2131747782, 1, textView, null);
            int i2 = fqd.xf;
            hrd.X(textView, i2, bqdVar);
            meVar.addView(textView, hyg.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(i94Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.MULTIPLY);
            meVar.addView(imageView, hyg.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            meVar.setLayoutParams(new co9(-1, -2));
            view = meVar;
        } else {
            View view4 = new View(i94Var.getContext());
            view4.setLayoutParams(new co9(-1, an.M(68.0f)));
            view = view4;
        }
        return new zm9(view);
    }
}
