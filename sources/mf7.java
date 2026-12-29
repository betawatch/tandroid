// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class mf7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mf7(mk7 mk7Var, long j, String str, Runnable runnable, e eVar, zud zudVar, Runnable runnable2) {
        this.b = mk7Var;
        this.c = j;
        this.d = str;
        this.e = runnable;
        this.f = eVar;
        this.g = zudVar;
        this.h = runnable2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj5;
                f5c f5cVar = (f5c) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                s45 s45Var = (s45) obj;
                if (tL_error == null) {
                    y1d y1dVar = (y1d) tLObject;
                    if (f5cVar == null) {
                        int size = y1dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                rvc rvcVar = y1dVar.updates.get(i);
                                if (rvcVar instanceof wyc) {
                                    aec aecVar = ((wyc) rvcVar).message.action;
                                    if (aecVar instanceof qec) {
                                        photo = aecVar.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (rvcVar instanceof zyc) {
                                        aec aecVar2 = ((zyc) rvcVar).message.action;
                                        if (aecVar2 instanceof qec) {
                                            photo = aecVar2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize y = pg4.y(photo.sizes, ex7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                mk7Var.getFileLoader().getClass();
                                File M = pg4.M(y, null, true, true);
                                mk7Var.getFileLoader().getClass();
                                pg4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = mob.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String k2 = mob.k(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                zt5.z().O(k, k2, au5.i(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = pg4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                mk7Var.getFileLoader().getClass();
                                File M2 = pg4.M(y2, null, true, true);
                                mk7Var.getFileLoader().getClass();
                                pg4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.d) != null) {
                                mk7Var.getFileLoader().getClass();
                                new File(str).renameTo(pg4.M(videoSize, "mp4", true, true));
                            }
                            mk7Var.W0(-this.c);
                        }
                    }
                    mk7Var.d4(y1dVar, false);
                    nm.h3(new y57(mk7Var, s45Var, (byte) 18));
                    break;
                }
                break;
            case 1:
                mk7 mk7Var2 = (mk7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj3;
                zud zudVar = (zud) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!mob.d(psb.b, tLObject) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    nm.h3(new yh7((Object) mk7Var2, (Object) tL_error, (Object) eVar, (Object) zudVar, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    nm.h3(new qh7((Object) mk7Var2, this.c, (Object) this.d, (Object) runnable, (byte) 16));
                    break;
                }
            case 2:
                final v4b v4bVar = (v4b) obj5;
                final ze zeVar = (ze) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.d;
                final long j = this.c;
                nm.h3(new Runnable() { // from class: f2b
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0274  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d8  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0379  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x036a  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0266  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        jhe jheVar;
                        TLRPC.Document document2;
                        String str5;
                        jhe jheVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        v4b v4bVar2;
                        float f;
                        float f2;
                        boolean z;
                        zeVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof ejd;
                        v4b v4bVar3 = v4b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                v4bVar3.i().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        ejd ejdVar = (ejd) tLObject2;
                        dz0 h = y69.h(1, v4bVar3.K0, v4bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(v4bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        cg0 cg0Var = new cg0(v4bVar3.getContext());
                        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        l9b.m1(imageReceiver, document3, ex7.p2);
                        linearLayout.addView(cg0Var, euh.t(ex7.p2, ex7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(v4bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        ane.X(textView, yle.Bi, v4bVar3.K0);
                        textView.setTypeface(nm.o());
                        textView.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
                        int M3 = nm.M(21.0f);
                        int i2 = yle.xi;
                        ShapeDrawable Z = yle.Z(M3, yle.u0(i2, v4bVar3.K0));
                        wme M4 = ane.M(i2);
                        ule uleVar = v4bVar3.K0;
                        textView.setBackground(Z);
                        ane.j(textView, Z, M4, null, uleVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, euh.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(v4bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        ane.X(textView2, yle.d5, v4bVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, euh.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = ejdVar.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            y69.q(null, null, 2131749249, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = ejdVar.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                y69.q(null, null, 2131749244, new Object[]{str8}, textView2);
                            } else {
                                y69.q(null, null, 2131749241, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(v4bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(v4bVar3, new an5[1], frameLayout, (byte) 28);
                        jhe jheVar3 = new jhe(v4bVar3.getContext(), v4bVar3.K0);
                        frameLayout.addView(jheVar3, euh.e(-1, -1, ex7.D1));
                        jheVar3.g(fj6.M0(2131749245, null), fj6.f0(ejdVar.initial_sale_date), null, null);
                        String M0 = fj6.M0(2131749246, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(ejdVar.initial_sale_stars);
                        sb3.append(" (~");
                        jheVar3.g(M0, l9b.j1(false, h50.k(sb3, ck0.h().e(ejdVar.initial_sale_price, ejdVar.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(ejdVar.flags, 1)) {
                            jheVar3.g(fj6.M0(2131749242, null), fj6.f0(ejdVar.last_sale_date), null, null);
                            int round = ((int) (Math.round((ejdVar.last_sale_price / ejdVar.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                jheVar = jheVar3;
                                jheVar.g(fj6.M0(2131749243, null), ck0.h().e(ejdVar.last_sale_price, ejdVar.currency), null, null);
                                if (TLObject.hasFlag(ejdVar.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    jheVar2 = jheVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    k2b k2bVar = new k2b(pVar, new s61[]{(s61) ((ghe) r3.getChildAt(1)).getChildAt(0)}, ejdVar, str7, (byte) 0);
                                    jhe jheVar4 = jheVar;
                                    TableRow f3 = jheVar4.f(fj6.M0(2131749240, null), ck0.h().e(ejdVar.floor_price, ejdVar.currency), "?", k2bVar, null);
                                    jheVar2 = jheVar4;
                                    f3.setOnClickListener(new yka(k2bVar, (byte) 9));
                                }
                                if (TLObject.hasFlag(ejdVar.flags, 8)) {
                                    k2b k2bVar2 = new k2b(pVar, new s61[]{(s61) ((ghe) r3.getChildAt(1)).getChildAt(0)}, ejdVar, str7, (byte) 1);
                                    TableRow f4 = jheVar2.f(fj6.M0(2131749248, str5), ck0.h().e(ejdVar.average_price, ejdVar.currency), "?", k2bVar2, null);
                                    f4.setOnClickListener(new yka(k2bVar2, (byte) 10));
                                }
                                linearLayout.addView(frameLayout, euh.t(-1, -2, 7, 0, 0, 0, 12));
                                if (ejdVar.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    w61 w61Var = new w61(v4bVar3.K0, v4bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) fj6.E(ejdVar.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new nn(document2, 1.5f, w61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) fj6.M0(2131749237, null));
                                    w61Var.i(nm.J2(spannableStringBuilder, false, nm.M(2.0f), nm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    v4bVar2 = v4bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    w61Var.setOnClickListener(new uh(v4bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(w61Var, euh.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    v4bVar2 = v4bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (ejdVar.fragment_listed_count > 0) {
                                    w61 w61Var2 = new w61(v4bVar2.K0, v4bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) fj6.E(ejdVar.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new nn(document2, 1.5f, w61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) fj6.M0(2131749238, str6));
                                    w61Var2.i(nm.J2(spannableStringBuilder2, false, nm.M(f2), nm.M(f)), false, z);
                                    w61Var2.setOnClickListener(new rz8(v4bVar2, ejdVar, (byte) 22));
                                    linearLayout.addView(w61Var2, euh.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.Q = linearLayout;
                                h.show();
                            }
                            jheVar3.f(fj6.M0(2131749243, null), ck0.h().e(ejdVar.last_sale_price, ejdVar.currency), "+" + fj6.E(round, ' ') + "%", null, null);
                        }
                        jheVar = jheVar3;
                        if (TLObject.hasFlag(ejdVar.flags, 4)) {
                        }
                        if (TLObject.hasFlag(ejdVar.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, euh.t(-1, -2, 7, 0, 0, 0, 12));
                        if (ejdVar.listed_count <= 0) {
                        }
                        if (ejdVar.fragment_listed_count > 0) {
                        }
                        h.Q = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final x3f x3fVar = (x3f) obj5;
                final dc7 dc7Var = (dc7) obj4;
                final p31 p31Var = (p31) obj3;
                final pk8 pk8Var = (pk8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                x3fVar.getClass();
                boolean z = tLObject instanceof chd;
                final String str5 = this.d;
                final long j2 = this.c;
                if (!z) {
                    final byte b2 = 1;
                    nm.h3(new Runnable() { // from class: d3f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            pk8 pk8Var2 = pk8Var;
                            p31 p31Var2 = p31Var;
                            String str6 = str5;
                            dc7 dc7Var2 = dc7Var;
                            x3f x3fVar2 = x3fVar;
                            x3fVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = dc7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                    x3fVar2.V.remove(p31Var2);
                                    nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = dc7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                    x3fVar2.V.remove(p31Var2);
                                    nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((chd) tLObject).result;
                    if (arrayList.size() > 0) {
                        nm.h3(new nk3(x3fVar, dc7Var, str5, tL_textWithEntities, arrayList.get(0), p31Var, pk8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        nm.h3(new Runnable() { // from class: d3f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                pk8 pk8Var2 = pk8Var;
                                p31 p31Var2 = p31Var;
                                String str6 = str5;
                                dc7 dc7Var2 = dc7Var;
                                x3f x3fVar2 = x3fVar;
                                x3fVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = dc7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                        x3fVar2.V.remove(p31Var2);
                                        nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = dc7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        x3fVar2.getMessagesStorage().e2(p31Var2.a, dc7Var2.k);
                                        x3fVar2.V.remove(p31Var2);
                                        nm.i3(pk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ mf7(mk7 mk7Var, f5c f5cVar, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, s45 s45Var) {
        this.b = mk7Var;
        this.e = f5cVar;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.d = str;
        this.c = j;
        this.h = s45Var;
    }

    public /* synthetic */ mf7(v4b v4bVar, ze zeVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = v4bVar;
        this.e = zeVar;
        this.f = document;
        this.d = str;
        this.g = str2;
        this.h = str3;
        this.c = j;
    }

    public /* synthetic */ mf7(x3f x3fVar, dc7 dc7Var, String str, p31 p31Var, pk8 pk8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = x3fVar;
        this.e = dc7Var;
        this.d = str;
        this.f = p31Var;
        this.g = pk8Var;
        this.c = j;
        this.h = tL_textWithEntities;
    }
}
