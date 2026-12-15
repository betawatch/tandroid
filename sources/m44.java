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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m44 extends zf9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ m54 G;
    public final h44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public l44 y;

    public m44(m54 m54Var, Context context) {
        this.G = m54Var;
        h44 h44Var = new h44(context, m54Var.d1, new la2(this, (byte) 25), new ex3(this, (byte) 4), m54Var.a2);
        this.c = h44Var;
        h44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        h44Var.setClipToPadding(false);
        h44Var.h3.r = false;
        h44Var.setNestedScrollingEnabled(false);
        h44Var.setDrawSelection(false);
        h44Var.setOnTouchListener(new i44(this, (byte) 0));
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        m54 m54Var = this.G;
        z34 z34Var = m54Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            fg9 adapter = z34Var.getAdapter();
            w34 w34Var = m54Var.S;
            if (adapter != w34Var) {
                z34Var.setAdapter(w34Var);
                this.E = false;
            }
            this.d = 0L;
            m54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        l44 l44Var = this.y;
        if (l44Var != null) {
            bm.r(l44Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        m54Var.W.d(true);
        l44 l44Var2 = new l44(this);
        this.y = l44Var2;
        bm.g3(l44Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        m54 m54Var = this.G;
        String[] strArr = m54Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        my6.d0(m54Var.d1).c2(true, str, str2, new tv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // fg9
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
    @Override // fg9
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

    @Override // fg9
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            odb odbVar = (odb) view;
            if (this.d != 0) {
                odbVar.a(0, fi6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                odbVar.a(0, fi6.M0(2131744435, null));
                return;
            } else {
                odbVar.a(0, fi6.M0(2131744434, null));
                return;
            }
        }
        v44 v44Var = (v44) view;
        v44Var.a = i;
        v44Var.e = null;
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
                str = i4 < arrayList2.size() ? ((iy6) arrayList2.get(i4)).a : ((iy6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                v44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            } else {
                v44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                v44Var.a(null, z);
                if (v44Var.getSpan() == null || v44Var.getSpan().document != document) {
                    v44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                v44Var.a(null, z);
                if (v44Var.getSpan() == null || v44Var.getSpan().getDocumentId() != l.longValue()) {
                    v44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                v44Var.a(oy3.f(str3), z);
                v44Var.setSpan(null);
            } else {
                v44Var.a(null, z);
                v44Var.setSpan(null);
            }
            v44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        v44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        if (document == null) {
        }
        v44Var.setTag(str4);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        m54 m54Var = this.G;
        rxb rxbVar = m54Var.a2;
        if (i == 0) {
            view = new v44(m54Var.getContext());
        } else if (i == 1) {
            View view2 = new View(m54Var.getContext());
            view2.setLayoutParams(new ng9(-1, m54Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new odb(m54Var.getContext(), true, false, m54Var.a2, m54Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams ng9Var = new ng9(-1, bm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(ng9Var);
            view = view3;
        } else if (i != 5) {
            kd kdVar = new kd((byte) 18, m54Var.getContext(), this);
            TextView textView = new TextView(m54Var.getContext());
            go4.u(16.0f, 2131747859, 1, textView, null);
            int i2 = vxb.xf;
            xyb.X(textView, i2, rxbVar);
            kdVar.addView(textView, x2f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(m54Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            xyb.s(imageView, i2, rxbVar, PorterDuff.Mode.MULTIPLY);
            kdVar.addView(imageView, x2f.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            kdVar.setLayoutParams(new ng9(-1, -2));
            view = kdVar;
        } else {
            View view4 = new View(m54Var.getContext());
            view4.setLayoutParams(new ng9(-1, bm.M(68.0f)));
            view = view4;
        }
        return new kf9(view);
    }
}
