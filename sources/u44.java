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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u44 extends jf9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ t54 J;
    public final p44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public t44 y;

    public u44(t54 t54Var, Context context) {
        this.J = t54Var;
        p44 p44Var = new p44(context, t54Var.g1, new fa2(this, (byte) 25), new tu3(this, (byte) 6), t54Var.d2);
        this.c = p44Var;
        p44Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), nm.M(5.0f));
        p44Var.setClipToPadding(false);
        p44Var.j3.r = false;
        p44Var.setNestedScrollingEnabled(false);
        p44Var.setDrawSelection(false);
        p44Var.setOnTouchListener(new q44(this, (byte) 0));
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        t54 t54Var = this.J;
        h44 h44Var = t54Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            of9 adapter = h44Var.getAdapter();
            f44 f44Var = t54Var.V;
            if (adapter != f44Var) {
                h44Var.setAdapter(f44Var);
                this.H = false;
            }
            this.d = 0L;
            t54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        t44 t44Var = this.y;
        if (t44Var != null) {
            nm.r(t44Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        t54Var.c0.d(true);
        t44 t44Var2 = new t44(this);
        this.y = t44Var2;
        nm.i3(t44Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        t54 t54Var = this.J;
        String[] strArr = t54Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        sy6.e0(t54Var.g1).d2(true, str, str2, new bw0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // of9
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
    @Override // of9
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

    @Override // of9
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            vbb vbbVar = (vbb) view;
            if (this.d != 0) {
                vbbVar.a(0, ki6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                vbbVar.a(0, ki6.M0(2131744328, null));
                return;
            } else {
                vbbVar.a(0, ki6.M0(2131744327, null));
                return;
            }
        }
        d54 d54Var = (d54) view;
        d54Var.a = i;
        d54Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        t54 t54Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = t54Var.getRecentEmoji().get(i4);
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
                d54Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
            } else {
                d54Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                d54Var.a(null, z);
                if (d54Var.getSpan() == null || d54Var.getSpan().document != document) {
                    d54Var.b(new nn(document, (Paint.FontMetricsInt) null), t54Var.c);
                }
            } else if (l != null) {
                d54Var.a(null, z);
                if (d54Var.getSpan() == null || d54Var.getSpan().getDocumentId() != l.longValue()) {
                    d54Var.b(new nn(l.longValue(), (Paint.FontMetricsInt) null), t54Var.c);
                }
            } else if (str3 != null) {
                d54Var.a(nz3.f(str3), z);
                d54Var.b(null, t54Var.c);
            } else {
                d54Var.a(null, z);
                d54Var.b(null, t54Var.c);
            }
            d54Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        d54Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        if (document == null) {
        }
        d54Var.setTag(str4);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        t54 t54Var = this.J;
        wie wieVar = t54Var.d2;
        if (i == 0) {
            view = new d54(t54Var.getContext());
        } else if (i == 1) {
            View view2 = new View(t54Var.getContext());
            view2.setLayoutParams(new wf9(-1, t54Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new vbb(t54Var.getContext(), true, false, t54Var.d2, t54Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams wf9Var = new wf9(-1, nm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(wf9Var);
            view = view3;
        } else if (i != 5) {
            ie ieVar = new ie((byte) 19, t54Var.getContext(), this);
            TextView textView = new TextView(t54Var.getContext());
            rh4.u(16.0f, 2131747782, 1, textView, null);
            int i2 = aje.xf;
            cke.X(textView, i2, wieVar);
            ieVar.addView(textView, nqh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(t54Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            cke.s(imageView, i2, wieVar, PorterDuff.Mode.MULTIPLY);
            ieVar.addView(imageView, nqh.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            ieVar.setLayoutParams(new wf9(-1, -2));
            view = ieVar;
        } else {
            View view4 = new View(t54Var.getContext());
            view4.setLayoutParams(new wf9(-1, nm.M(68.0f)));
            view = view4;
        }
        return new ue9(view);
    }
}
