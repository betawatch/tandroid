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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n84 extends tn9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ n94 J;
    public final i84 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public m84 y;

    public n84(n94 n94Var, Context context) {
        this.J = n94Var;
        i84 i84Var = new i84(context, n94Var.g1, new nc2(this, (byte) 25), new yx3(this, (byte) 6), n94Var.d2);
        this.c = i84Var;
        i84Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), cn.M(5.0f));
        i84Var.setClipToPadding(false);
        i84Var.j3.r = false;
        i84Var.setNestedScrollingEnabled(false);
        i84Var.setDrawSelection(false);
        i84Var.setOnTouchListener(new j84(this, (byte) 0));
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        n94 n94Var = this.J;
        a84 a84Var = n94Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            zn9 adapter = a84Var.getAdapter();
            y74 y74Var = n94Var.V;
            if (adapter != y74Var) {
                a84Var.setAdapter(y74Var);
                this.H = false;
            }
            this.d = 0L;
            n94Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        m84 m84Var = this.y;
        if (m84Var != null) {
            cn.r(m84Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        n94Var.c0.d(true);
        m84 m84Var2 = new m84(this);
        this.y = m84Var2;
        cn.h3(m84Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        n94 n94Var = this.J;
        String[] strArr = n94Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        i57.e0(n94Var.g1).d2(true, str, str2, new fx0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // zn9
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
    @Override // zn9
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

    @Override // zn9
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            lmb lmbVar = (lmb) view;
            if (this.d != 0) {
                lmbVar.a(0, uo6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                lmbVar.a(0, uo6.M0(2131744328, null));
                return;
            } else {
                lmbVar.a(0, uo6.M0(2131744327, null));
                return;
            }
        }
        w84 w84Var = (w84) view;
        w84Var.a = i;
        w84Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        n94 n94Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = n94Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((e57) arrayList2.get(i4)).a : ((e57) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                w84Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
            } else {
                w84Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                w84Var.a(null, z);
                if (w84Var.getSpan() == null || w84Var.getSpan().document != document) {
                    w84Var.b(new co(document, (Paint.FontMetricsInt) null), n94Var.c);
                }
            } else if (l != null) {
                w84Var.a(null, z);
                if (w84Var.getSpan() == null || w84Var.getSpan().getDocumentId() != l.longValue()) {
                    w84Var.b(new co(l.longValue(), (Paint.FontMetricsInt) null), n94Var.c);
                }
            } else if (str3 != null) {
                w84Var.a(s24.f(str3), z);
                w84Var.b(null, n94Var.c);
            } else {
                w84Var.a(null, z);
                w84Var.b(null, n94Var.c);
            }
            w84Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        w84Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        if (document == null) {
        }
        w84Var.setTag(str4);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        n94 n94Var = this.J;
        z6c z6cVar = n94Var.d2;
        if (i == 0) {
            view = new w84(n94Var.getContext());
        } else if (i == 1) {
            View view2 = new View(n94Var.getContext());
            view2.setLayoutParams(new ho9(-1, n94Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new lmb(n94Var.getContext(), true, false, n94Var.d2, n94Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams ho9Var = new ho9(-1, cn.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(ho9Var);
            view = view3;
        } else if (i != 5) {
            me meVar = new me((byte) 18, n94Var.getContext(), this);
            TextView textView = new TextView(n94Var.getContext());
            pl4.u(16.0f, 2131747782, 1, textView, null);
            int i2 = d7c.xf;
            f8c.X(textView, i2, z6cVar);
            meVar.addView(textView, eff.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(n94Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
            meVar.addView(imageView, eff.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            meVar.setLayoutParams(new ho9(-1, -2));
            view = meVar;
        } else {
            View view4 = new View(n94Var.getContext());
            view4.setLayoutParams(new ho9(-1, cn.M(68.0f)));
            view = view4;
        }
        return new en9(view);
    }
}
