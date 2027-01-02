// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bg2 implements RemoteViewsService.RemoteViewsFactory {
    public ArrayList a;
    public Context b;
    public int c;
    public l5 d;
    public Paint e;
    public RectF f;
    public xj6 g;
    public xj6 h;
    public boolean i;

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getCount() {
        if (this.i) {
            return 1;
        }
        return this.a.size() + 1;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getLoadingView() {
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:117|(1:119)(2:128|(1:130)(9:131|(1:133)(1:135)|134|121|122|123|124|99|100))|120|121|122|123|124|99|100) */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x03dc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03dd, code lost:
    
        xc4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x028e, code lost:
    
        if ((r0 instanceof k9c) == false) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x05af  */
    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RemoteViews getViewAt(int i) {
        jlb jlbVar;
        w8d w8dVar;
        TLRPC.FileLocation fileLocation;
        String str;
        TLRPC.FileLocation fileLocation2;
        cob cobVar;
        boolean z;
        Bitmap decodeFile;
        n57 n57Var;
        krb krbVar;
        int i2;
        int i3;
        int i4;
        jlb O0;
        w8d w8dVar2;
        CharSequence charSequence;
        SpannableStringBuilder valueOf;
        char c;
        char c2;
        String charSequence2;
        char c3;
        char c4;
        SpannableStringBuilder spannableStringBuilder;
        CharSequence charSequence3;
        CharSequence charSequence4;
        md0 md0Var;
        u9d u9dVar;
        ArrayList arrayList = this.a;
        Context context = this.b;
        l5 l5Var = this.d;
        if (this.i) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_deleted);
            remoteViews.setTextViewText(R.id.widget_deleted_text, md6.M0(2131742121, null));
            return remoteViews;
        }
        if (i >= arrayList.size()) {
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.widget_edititem);
            remoteViews2.setTextViewText(R.id.widget_edititem_text, md6.M0(2131743608, null));
            Bundle bundle = new Bundle();
            bundle.putInt("appWidgetId", this.c);
            bundle.putInt("appWidgetType", 0);
            bundle.putInt("currentAccount", l5Var.a);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            remoteViews2.setOnClickFillInIntent(R.id.widget_edititem, intent);
            return remoteViews2;
        }
        Long l = (Long) arrayList.get(i);
        CharSequence charSequence5 = "";
        if (pth.D(l.longValue())) {
            w8dVar = rd7.w1(l5Var.a).b2(l);
            if (w8dVar != null) {
                str = hif.D(w8dVar) ? md6.M0(2131745430, null) : hif.B(w8dVar) ? md6.M0(2131745795, null) : hif.z(w8dVar) ? md6.M0(2131748970, null) : wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                if (hif.B(w8dVar) || hif.D(w8dVar) || (u9dVar = w8dVar.photo) == null || (fileLocation = u9dVar.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                    jlbVar = null;
                    fileLocation = null;
                } else {
                    jlbVar = null;
                }
            } else {
                jlbVar = null;
                fileLocation = null;
                str = "";
            }
        } else {
            int i5 = l5Var.a;
            int i6 = l5Var.a;
            jlb O02 = rd7.w1(i5).O0(Long.valueOf(-l.longValue()));
            if (O02 != null) {
                if (lc2.p0(O02)) {
                    String i7 = dp4.i(i6, O02, false);
                    jlb O03 = rd7.w1(i6).O0(Long.valueOf(O02.linked_monoforum_id));
                    if (O03 == null || (cobVar = O03.photo) == null || (fileLocation2 = cobVar.photo_small) == null || fileLocation2.volume_id == 0 || fileLocation2.local_id == 0) {
                        fileLocation2 = null;
                    }
                    fileLocation = fileLocation2;
                    str = i7;
                } else {
                    str = O02.title;
                    cob cobVar2 = O02.photo;
                    if (cobVar2 == null || (fileLocation = cobVar2.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                        jlbVar = O02;
                        w8dVar = null;
                        fileLocation = null;
                    }
                }
                jlbVar = O02;
                w8dVar = null;
            } else {
                jlbVar = O02;
                w8dVar = null;
                fileLocation = null;
                str = "";
            }
        }
        RemoteViews remoteViews3 = new RemoteViews(context.getPackageName(), R.layout.shortcut_widget_item);
        remoteViews3.setTextViewText(R.id.shortcut_widget_item_text, str);
        if (fileLocation != null) {
            try {
                sc4.I(yhf.w0);
                decodeFile = BitmapFactory.decodeFile(sc4.M(fileLocation, null, true, true).toString());
            } catch (Throwable th) {
                th = th;
                z = true;
                xc4.g(th, z);
                n57Var = (n57) this.h.f(l.longValue());
                krbVar = (krb) this.g.f(l.longValue());
                if (n57Var != null) {
                }
                if (krbVar != null) {
                }
                i3 = 0;
                remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
                Bundle bundle2 = new Bundle();
                if (pth.D(l.longValue())) {
                }
                bundle2.putInt("currentAccount", l5Var.a);
                Intent intent2 = new Intent();
                intent2.putExtras(bundle2);
                remoteViews3.setOnClickFillInIntent(R.id.shortcut_widget_item, intent2);
                remoteViews3.setViewVisibility(R.id.shortcut_widget_item_divider, i == getCount() ? 8 : i3);
                return remoteViews3;
            }
        } else {
            decodeFile = null;
        }
        try {
            int M = pm.M(48.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(0);
            Canvas canvas = new Canvas(createBitmap);
            if (decodeFile == null) {
                if (w8dVar != null) {
                    md0Var = new md0(0, w8dVar);
                    if (hif.B(w8dVar)) {
                        md0Var.f(12);
                    } else if (hif.D(w8dVar)) {
                        md0Var.f(1);
                    }
                } else {
                    md0Var = new md0((ave) null);
                    int i8 = l5Var.a;
                    md0Var.o(jlbVar);
                }
                md0Var.setBounds(0, 0, M, M);
                md0Var.draw(canvas);
            } else {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                if (this.e == null) {
                    this.e = new Paint(1);
                    this.f = new RectF();
                }
                float width = M / decodeFile.getWidth();
                canvas.save();
                canvas.scale(width, width);
                this.e.setShader(bitmapShader);
                this.f.set(0.0f, 0.0f, decodeFile.getWidth(), decodeFile.getHeight());
                canvas.drawRoundRect(this.f, decodeFile.getWidth(), decodeFile.getHeight(), this.e);
                canvas.restore();
            }
            canvas.setBitmap(null);
            remoteViews3.setImageViewBitmap(R.id.shortcut_widget_item_avatar, createBitmap);
        } catch (Throwable th2) {
            th = th2;
            z = true;
            xc4.g(th, z);
            n57Var = (n57) this.h.f(l.longValue());
            krbVar = (krb) this.g.f(l.longValue());
            if (n57Var != null) {
            }
            if (krbVar != null) {
            }
            i3 = 0;
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
            Bundle bundle22 = new Bundle();
            if (pth.D(l.longValue())) {
            }
            bundle22.putInt("currentAccount", l5Var.a);
            Intent intent22 = new Intent();
            intent22.putExtras(bundle22);
            remoteViews3.setOnClickFillInIntent(R.id.shortcut_widget_item, intent22);
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_divider, i == getCount() ? 8 : i3);
            return remoteViews3;
        }
        n57Var = (n57) this.h.f(l.longValue());
        krbVar = (krb) this.g.f(l.longValue());
        if (n57Var != null) {
            long d1 = n57Var.d1();
            if (pth.D(d1)) {
                w8dVar2 = rd7.w1(l5Var.a).b2(Long.valueOf(d1));
                O0 = null;
            } else {
                O0 = rd7.w1(l5Var.a).O0(Long.valueOf(-d1));
                w8dVar2 = null;
            }
            int color = context.getResources().getColor(R.color.widget_text);
            if (n57Var.k instanceof ogc) {
                if (lc2.T(jlbVar)) {
                    b9c b9cVar = n57Var.k.action;
                    charSequence4 = charSequence5;
                    if (!(b9cVar instanceof vac)) {
                        charSequence4 = charSequence5;
                    }
                    color = context.getResources().getColor(R.color.widget_action_text);
                    charSequence3 = charSequence4;
                }
                charSequence4 = n57Var.v;
                color = context.getResources().getColor(R.color.widget_action_text);
                charSequence3 = charSequence4;
            } else {
                String str2 = "🎧 ";
                if (jlbVar == null || O0 != null || (lc2.T(jlbVar) && !lc2.n0(jlbVar))) {
                    a9c a9cVar = n57Var.k;
                    fec fecVar = a9cVar.media;
                    if ((fecVar instanceof zec) && (fecVar.photo instanceof TLRPC.TL_photoEmpty) && fecVar.ttl_seconds != 0) {
                        charSequence3 = md6.M0(2131753900, null);
                    } else if ((fecVar instanceof kec) && (fecVar.document instanceof ssb) && fecVar.ttl_seconds != 0) {
                        charSequence3 = md6.M0(2131753885, null);
                    } else if (n57Var.z != null) {
                        if (n57.Z4(a9cVar)) {
                            str2 = "📹 ";
                        } else if (n57.f5(n57Var.k)) {
                            str2 = "🎤 ";
                        } else if (!n57Var.W3()) {
                            str2 = n57.f4(n57Var.k) ? "🖼 " : "📎 ";
                        }
                        charSequence3 = str2 + ((Object) n57Var.z);
                    } else {
                        if (fecVar instanceof bfc) {
                            charSequence = "📊 " + ((bfc) fecVar).poll.question.text;
                        } else if (fecVar instanceof oec) {
                            charSequence = "🎮 " + n57Var.k.media.game.title;
                        } else if (n57Var.D == 14) {
                            charSequence = tm6.q("🎧 ", n57Var.B1(true), " - ", n57Var.D1(true));
                        } else {
                            charSequence = n57Var.v;
                            pm.z1(charSequence, n57Var.b2, null);
                        }
                        CharSequence charSequence6 = charSequence;
                        charSequence3 = charSequence6;
                        if (n57Var.k.media != null) {
                            charSequence3 = charSequence6;
                            if (!n57Var.T3()) {
                                color = context.getResources().getColor(R.color.widget_action_text);
                                charSequence3 = charSequence6;
                            }
                        }
                    }
                } else {
                    String M0 = n57Var.c4() ? md6.M0(2131750383, null) : w8dVar2 != null ? hif.k(w8dVar2, true).replace("\n", "") : "DELETED";
                    CharSequence charSequence7 = n57Var.z;
                    try {
                        if (charSequence7 != null) {
                            String charSequence8 = charSequence7.toString();
                            if (charSequence8.length() > 150) {
                                charSequence8 = charSequence8.substring(0, jq7.f2);
                            }
                            if (n57.Z4(n57Var.k)) {
                                str2 = "📹 ";
                            } else if (n57.f5(n57Var.k)) {
                                str2 = "🎤 ";
                            } else if (!n57Var.W3()) {
                                str2 = n57.f4(n57Var.k) ? "🖼 " : "📎 ";
                            }
                            valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", str2 + charSequence8.replace('\n', ' '), M0));
                        } else if (n57Var.k.media == null || n57Var.T3()) {
                            String str3 = n57Var.k.message;
                            if (str3 != null) {
                                if (str3.length() > 150) {
                                    c = 0;
                                    str3 = str3.substring(0, jq7.f2);
                                } else {
                                    c = 0;
                                }
                                Object[] objArr = new Object[2];
                                objArr[c] = str3.replace('\n', ' ').trim();
                                objArr[1] = M0;
                                valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr));
                            } else {
                                valueOf = SpannableStringBuilder.valueOf("");
                            }
                        } else {
                            color = context.getResources().getColor(R.color.widget_action_text);
                            fec fecVar2 = n57Var.k.media;
                            if (fecVar2 instanceof bfc) {
                                charSequence2 = tm6.p("📊 \u2068", ((bfc) fecVar2).poll.question.text, "\u2069");
                            } else if (fecVar2 instanceof oec) {
                                charSequence2 = tm6.p("🎮 \u2068", fecVar2.game.title, "\u2069");
                            } else {
                                if (n57Var.D == 14) {
                                    c2 = 1;
                                    charSequence2 = b50.j("🎧 \u2068", n57Var.B1(true), " - ", n57Var.D1(true), "\u2069");
                                } else {
                                    c2 = 1;
                                    charSequence2 = n57Var.v.toString();
                                }
                                c3 = ' ';
                                c4 = '\n';
                                String replace = charSequence2.replace(c4, c3);
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = replace;
                                objArr2[c2] = M0;
                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr2));
                                valueOf2.setSpan(new to4(eve.i9, null), M0.length() + 2, valueOf2.length(), 33);
                                spannableStringBuilder = valueOf2;
                                spannableStringBuilder.setSpan(new to4(eve.e9, null), 0, M0.length() + 1, 33);
                                charSequence3 = spannableStringBuilder;
                            }
                            c3 = ' ';
                            c4 = '\n';
                            c2 = 1;
                            String replace2 = charSequence2.replace(c4, c3);
                            Object[] objArr22 = new Object[2];
                            objArr22[0] = replace2;
                            objArr22[c2] = M0;
                            SpannableStringBuilder valueOf22 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr22));
                            valueOf22.setSpan(new to4(eve.i9, null), M0.length() + 2, valueOf22.length(), 33);
                            spannableStringBuilder = valueOf22;
                            spannableStringBuilder.setSpan(new to4(eve.e9, null), 0, M0.length() + 1, 33);
                            charSequence3 = spannableStringBuilder;
                        }
                        spannableStringBuilder.setSpan(new to4(eve.e9, null), 0, M0.length() + 1, 33);
                        charSequence3 = spannableStringBuilder;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        charSequence3 = spannableStringBuilder;
                    }
                    spannableStringBuilder = valueOf;
                }
            }
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, md6.e1(n57Var.k.date));
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_message, charSequence3.toString());
            remoteViews3.setTextColor(R.id.shortcut_widget_item_message, color);
        } else {
            if (krbVar == null || (i2 = krbVar.last_message_date) == 0) {
                remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, "");
            } else {
                remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, md6.e1(i2));
            }
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_message, "");
        }
        if (krbVar != null || (i4 = krbVar.unread_count) <= 0) {
            i3 = 0;
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
        } else {
            i3 = 0;
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_badge, String.format("%d", Integer.valueOf(i4)));
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 0);
            if (rd7.w1(l5Var.a).t2(krbVar.id, 0L, null)) {
                remoteViews3.setInt(R.id.shortcut_widget_item_badge, "setBackgroundResource", R.drawable.widget_badge_muted_background);
            } else {
                remoteViews3.setInt(R.id.shortcut_widget_item_badge, "setBackgroundResource", R.drawable.widget_badge_background);
            }
        }
        Bundle bundle222 = new Bundle();
        if (pth.D(l.longValue())) {
            bundle222.putLong("userId", l.longValue());
        } else {
            bundle222.putLong("chatId", -l.longValue());
        }
        bundle222.putInt("currentAccount", l5Var.a);
        Intent intent222 = new Intent();
        intent222.putExtras(bundle222);
        remoteViews3.setOnClickFillInIntent(R.id.shortcut_widget_item, intent222);
        remoteViews3.setViewVisibility(R.id.shortcut_widget_item_divider, i == getCount() ? 8 : i3);
        return remoteViews3;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onCreate() {
        a.v();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDataSetChanged() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        xj6 xj6Var = this.h;
        xj6Var.b();
        l5 l5Var = this.d;
        if (l5Var != null) {
            int i = l5Var.a;
            if (yhf.h(i).o()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                xj6 xj6Var2 = new xj6();
                hg7 c0 = hg7.c0(i);
                int i2 = this.c;
                xj6 xj6Var3 = this.g;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                c0.a.b(new pf7(c0, i2, arrayList, 0, xj6Var3, xj6Var2, arrayList3, arrayList2, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (Exception e) {
                    c0.p(e, true);
                }
                rd7.w1(i).o4(arrayList2, true);
                rd7.w1(i).h4(arrayList3, true);
                xj6Var.b();
                int m = xj6Var2.m();
                for (int i3 = 0; i3 < m; i3++) {
                    xj6Var.k(xj6Var2.j(i3), new n57(l5Var.a, (a9c) xj6Var2.n(i3), (xj6) null, (xj6) null, false, true));
                }
            }
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
    }
}
