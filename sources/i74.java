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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i74 extends an9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ i84 J;
    public final d74 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public h74 y;

    public i74(i84 i84Var, Context context) {
        this.J = i84Var;
        d74 d74Var = new d74(context, i84Var.g1, new ob2(this, (byte) 25), new b04(this, (byte) 3), i84Var.d2);
        this.c = d74Var;
        d74Var.setPadding(cm.M(10.0f), 0, cm.M(10.0f), cm.M(5.0f));
        d74Var.setClipToPadding(false);
        d74Var.k3.r = false;
        d74Var.setNestedScrollingEnabled(false);
        d74Var.setDrawSelection(false);
        d74Var.setOnTouchListener(new e74(this, (byte) 0));
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        i84 i84Var = this.J;
        v64 v64Var = i84Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            gn9 adapter = v64Var.getAdapter();
            t64 t64Var = i84Var.V;
            if (adapter != t64Var) {
                v64Var.setAdapter(t64Var);
                this.H = false;
            }
            this.d = 0L;
            i84Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        h74 h74Var = this.y;
        if (h74Var != null) {
            cm.r(h74Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        i84Var.c0.d(true);
        h74 h74Var2 = new h74(this);
        this.y = h74Var2;
        cm.g3(h74Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        i84 i84Var = this.J;
        String[] strArr = i84Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        l47.d0(i84Var.g1).c2(true, str, str2, new hw0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // gn9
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
    @Override // gn9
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

    @Override // gn9
    public final void f() {
        this.c.k3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = co9Var.f;
        View view = co9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            mlb mlbVar = (mlb) view;
            if (this.d != 0) {
                mlbVar.a(0, on6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                mlbVar.a(0, on6.M0(2131744399, null));
                return;
            } else {
                mlbVar.a(0, on6.M0(2131744398, null));
                return;
            }
        }
        r74 r74Var = (r74) view;
        r74Var.a = i;
        r74Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        i84 i84Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = i84Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((h47) arrayList2.get(i4)).a : ((h47) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                r74Var.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
            } else {
                r74Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                r74Var.a(null, z);
                if (r74Var.getSpan() == null || r74Var.getSpan().document != document) {
                    r74Var.b(new cn(document, (Paint.FontMetricsInt) null), i84Var.c);
                }
            } else if (l != null) {
                r74Var.a(null, z);
                if (r74Var.getSpan() == null || r74Var.getSpan().getDocumentId() != l.longValue()) {
                    r74Var.b(new cn(l.longValue(), (Paint.FontMetricsInt) null), i84Var.c);
                }
            } else if (str3 != null) {
                r74Var.a(m14.f(str3), z);
                r74Var.b(null, i84Var.c);
            } else {
                r74Var.a(null, z);
                r74Var.b(null, i84Var.c);
            }
            r74Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        r74Var.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
        if (document == null) {
        }
        r74Var.setTag(str4);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        i84 i84Var = this.J;
        f6c f6cVar = i84Var.d2;
        if (i == 0) {
            view = new r74(i84Var.getContext());
        } else if (i == 1) {
            View view2 = new View(i84Var.getContext());
            view2.setLayoutParams(new on9(-1, i84Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new mlb(i84Var.getContext(), true, false, i84Var.d2, i84Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams on9Var = new on9(-1, cm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(on9Var);
            view = view3;
        } else if (i != 5) {
            ld ldVar = new ld((byte) 18, i84Var.getContext(), this);
            TextView textView = new TextView(i84Var.getContext());
            nk4.u(16.0f, 2131747823, 1, textView, null);
            int i2 = j6c.xf;
            m7c.X(textView, i2, f6cVar);
            ldVar.addView(textView, zdf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(i84Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
            ldVar.addView(imageView, zdf.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            ldVar.setLayoutParams(new on9(-1, -2));
            view = ldVar;
        } else {
            View view4 = new View(i84Var.getContext());
            view4.setLayoutParams(new on9(-1, cm.M(68.0f)));
            view = view4;
        }
        return new lm9(view);
    }
}
