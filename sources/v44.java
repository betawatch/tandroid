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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v44 extends bh9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ u54 J;
    public final q44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public u44 y;

    public v44(u54 u54Var, Context context) {
        this.J = u54Var;
        q44 q44Var = new q44(context, u54Var.g1, new ga2(this, (byte) 25), new uu3(this, (byte) 6), u54Var.d2);
        this.c = q44Var;
        q44Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), nm.M(5.0f));
        q44Var.setClipToPadding(false);
        q44Var.j3.r = false;
        q44Var.setNestedScrollingEnabled(false);
        q44Var.setDrawSelection(false);
        q44Var.setOnTouchListener(new r44(this, (byte) 0));
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        u54 u54Var = this.J;
        i44 i44Var = u54Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            gh9 adapter = i44Var.getAdapter();
            g44 g44Var = u54Var.V;
            if (adapter != g44Var) {
                i44Var.setAdapter(g44Var);
                this.H = false;
            }
            this.d = 0L;
            u54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        u44 u44Var = this.y;
        if (u44Var != null) {
            nm.r(u44Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        u54Var.c0.d(true);
        u44 u44Var2 = new u44(this);
        this.y = u44Var2;
        nm.i3(u44Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        u54 u54Var = this.J;
        String[] strArr = u54Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        zz6.e0(u54Var.g1).d2(true, str, str2, new bw0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // gh9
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
    @Override // gh9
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

    @Override // gh9
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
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
                odbVar.a(0, fj6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                odbVar.a(0, fj6.M0(2131744295, null));
                return;
            } else {
                odbVar.a(0, fj6.M0(2131744294, null));
                return;
            }
        }
        e54 e54Var = (e54) view;
        e54Var.a = i;
        e54Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        u54 u54Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = u54Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((vz6) arrayList2.get(i4)).a : ((vz6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                e54Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
            } else {
                e54Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                e54Var.a(null, z);
                if (e54Var.getSpan() == null || e54Var.getSpan().document != document) {
                    e54Var.b(new nn(document, (Paint.FontMetricsInt) null), u54Var.c);
                }
            } else if (l != null) {
                e54Var.a(null, z);
                if (e54Var.getSpan() == null || e54Var.getSpan().getDocumentId() != l.longValue()) {
                    e54Var.b(new nn(l.longValue(), (Paint.FontMetricsInt) null), u54Var.c);
                }
            } else if (str3 != null) {
                e54Var.a(oz3.f(str3), z);
                e54Var.b(null, u54Var.c);
            } else {
                e54Var.a(null, z);
                e54Var.b(null, u54Var.c);
            }
            e54Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        e54Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        if (document == null) {
        }
        e54Var.setTag(str4);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        u54 u54Var = this.J;
        ule uleVar = u54Var.d2;
        if (i == 0) {
            view = new e54(u54Var.getContext());
        } else if (i == 1) {
            View view2 = new View(u54Var.getContext());
            view2.setLayoutParams(new oh9(-1, u54Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new odb(u54Var.getContext(), true, false, u54Var.d2, u54Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams oh9Var = new oh9(-1, nm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(oh9Var);
            view = view3;
        } else if (i != 5) {
            ie ieVar = new ie((byte) 19, u54Var.getContext(), this);
            TextView textView = new TextView(u54Var.getContext());
            sh4.u(16.0f, 2131747749, 1, textView, null);
            int i2 = yle.xf;
            ane.X(textView, i2, uleVar);
            ieVar.addView(textView, euh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(u54Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            ane.s(imageView, i2, uleVar, PorterDuff.Mode.MULTIPLY);
            ieVar.addView(imageView, euh.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            ieVar.setLayoutParams(new oh9(-1, -2));
            view = ieVar;
        } else {
            View view4 = new View(u54Var.getContext());
            view4.setLayoutParams(new oh9(-1, nm.M(68.0f)));
            view = view4;
        }
        return new mg9(view);
    }
}
