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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ii2 implements RemoteViewsService.RemoteViewsFactory {
    public ArrayList a;
    public Context b;
    public int c;
    public j5 d;
    public Paint e;
    public RectF f;
    public xo6 g;
    public xo6 h;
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
    
        tg4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x028e, code lost:
    
        if ((r0 instanceof pbc) == false) goto L110;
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
        tub tubVar;
        qzc qzcVar;
        TLRPC.FileLocation fileLocation;
        String str;
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        boolean z;
        Bitmap decodeFile;
        xa7 xa7Var;
        yxb yxbVar;
        int i2;
        int i3;
        int i4;
        tub O0;
        qzc qzcVar2;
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
        sd0 sd0Var;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ArrayList arrayList = this.a;
        Context context = this.b;
        j5 j5Var = this.d;
        if (this.i) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_deleted);
            remoteViews.setTextViewText(R.id.widget_deleted_text, ki6.M0(2131742220, null));
            return remoteViews;
        }
        if (i >= arrayList.size()) {
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.widget_edititem);
            remoteViews2.setTextViewText(R.id.widget_edititem_text, ki6.M0(2131743706, null));
            Bundle bundle = new Bundle();
            bundle.putInt("appWidgetId", this.c);
            bundle.putInt("appWidgetType", 0);
            bundle.putInt("currentAccount", j5Var.a);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            remoteViews2.setOnClickFillInIntent(R.id.widget_edititem, intent);
            return remoteViews2;
        }
        Long l = (Long) arrayList.get(i);
        CharSequence charSequence5 = "";
        if (fj3.D(l.longValue())) {
            qzcVar = gj7.w1(j5Var.a).b2(l);
            if (qzcVar != null) {
                str = n6f.D(qzcVar) ? ki6.M0(2131745463, null) : n6f.B(qzcVar) ? ki6.M0(2131745828, null) : n6f.z(qzcVar) ? ki6.M0(2131748970, null) : hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                if (n6f.B(qzcVar) || n6f.D(qzcVar) || (userProfilePhoto = qzcVar.photo) == null || (fileLocation = userProfilePhoto.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                    tubVar = null;
                    fileLocation = null;
                } else {
                    tubVar = null;
                }
            } else {
                tubVar = null;
                fileLocation = null;
                str = "";
            }
        } else {
            int i5 = j5Var.a;
            int i6 = j5Var.a;
            tub O02 = gj7.w1(i5).O0(Long.valueOf(-l.longValue()));
            if (O02 != null) {
                if (pe2.p0(O02)) {
                    String i7 = kt4.i(i6, O02, false);
                    tub O03 = gj7.w1(i6).O0(Long.valueOf(O02.linked_monoforum_id));
                    if (O03 == null || (chatPhoto = O03.photo) == null || (fileLocation2 = chatPhoto.photo_small) == null || fileLocation2.volume_id == 0 || fileLocation2.local_id == 0) {
                        fileLocation2 = null;
                    }
                    fileLocation = fileLocation2;
                    str = i7;
                } else {
                    str = O02.title;
                    TLRPC.ChatPhoto chatPhoto2 = O02.photo;
                    if (chatPhoto2 == null || (fileLocation = chatPhoto2.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                        tubVar = O02;
                        qzcVar = null;
                        fileLocation = null;
                    }
                }
                tubVar = O02;
                qzcVar = null;
            } else {
                tubVar = O02;
                qzcVar = null;
                fileLocation = null;
                str = "";
            }
        }
        RemoteViews remoteViews3 = new RemoteViews(context.getPackageName(), R.layout.shortcut_widget_item);
        remoteViews3.setTextViewText(R.id.shortcut_widget_item_text, str);
        if (fileLocation != null) {
            try {
                og4.I(b6f.w0);
                decodeFile = BitmapFactory.decodeFile(og4.M(fileLocation, null, true, true).toString());
            } catch (Throwable th) {
                th = th;
                z = true;
                tg4.g(th, z);
                xa7Var = (xa7) this.h.f(l.longValue());
                yxbVar = (yxb) this.g.f(l.longValue());
                if (xa7Var != null) {
                }
                if (yxbVar != null) {
                }
                i3 = 0;
                remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
                Bundle bundle2 = new Bundle();
                if (fj3.D(l.longValue())) {
                }
                bundle2.putInt("currentAccount", j5Var.a);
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
            int M = nm.M(48.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(0);
            Canvas canvas = new Canvas(createBitmap);
            if (decodeFile == null) {
                if (qzcVar != null) {
                    sd0Var = new sd0(0, qzcVar);
                    if (n6f.B(qzcVar)) {
                        sd0Var.f(12);
                    } else if (n6f.D(qzcVar)) {
                        sd0Var.f(1);
                    }
                } else {
                    sd0Var = new sd0((wie) null);
                    int i8 = j5Var.a;
                    sd0Var.o(tubVar);
                }
                sd0Var.setBounds(0, 0, M, M);
                sd0Var.draw(canvas);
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
            tg4.g(th, z);
            xa7Var = (xa7) this.h.f(l.longValue());
            yxbVar = (yxb) this.g.f(l.longValue());
            if (xa7Var != null) {
            }
            if (yxbVar != null) {
            }
            i3 = 0;
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
            Bundle bundle22 = new Bundle();
            if (fj3.D(l.longValue())) {
            }
            bundle22.putInt("currentAccount", j5Var.a);
            Intent intent22 = new Intent();
            intent22.putExtras(bundle22);
            remoteViews3.setOnClickFillInIntent(R.id.shortcut_widget_item, intent22);
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_divider, i == getCount() ? 8 : i3);
            return remoteViews3;
        }
        xa7Var = (xa7) this.h.f(l.longValue());
        yxbVar = (yxb) this.g.f(l.longValue());
        if (xa7Var != null) {
            long d1 = xa7Var.d1();
            if (fj3.D(d1)) {
                qzcVar2 = gj7.w1(j5Var.a).b2(Long.valueOf(d1));
                O0 = null;
            } else {
                O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-d1));
                qzcVar2 = null;
            }
            int color = context.getResources().getColor(R.color.widget_text);
            if (xa7Var.k instanceof TLRPC.TL_messageService) {
                if (pe2.T(tubVar)) {
                    ibc ibcVar = xa7Var.k.action;
                    charSequence4 = charSequence5;
                    if (!(ibcVar instanceof ycc)) {
                        charSequence4 = charSequence5;
                    }
                    color = context.getResources().getColor(R.color.widget_action_text);
                    charSequence3 = charSequence4;
                }
                charSequence4 = xa7Var.v;
                color = context.getResources().getColor(R.color.widget_action_text);
                charSequence3 = charSequence4;
            } else {
                String str2 = "🎧 ";
                if (tubVar == null || O0 != null || (pe2.T(tubVar) && !pe2.n0(tubVar))) {
                    TLRPC.Message message = xa7Var.k;
                    TLRPC.MessageMedia messageMedia = message.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                        charSequence3 = ki6.M0(2131753900, null);
                    } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (messageMedia.document instanceof TLRPC.TL_documentEmpty) && messageMedia.ttl_seconds != 0) {
                        charSequence3 = ki6.M0(2131753885, null);
                    } else if (xa7Var.z != null) {
                        if (xa7.Y4(message)) {
                            str2 = "📹 ";
                        } else if (xa7.e5(xa7Var.k)) {
                            str2 = "🎤 ";
                        } else if (!xa7Var.V3()) {
                            str2 = xa7.e4(xa7Var.k) ? "🖼 " : "📎 ";
                        }
                        charSequence3 = str2 + ((Object) xa7Var.z);
                    } else {
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            charSequence = "📊 " + ((TLRPC.TL_messageMediaPoll) messageMedia).poll.question.text;
                        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                            charSequence = "🎮 " + xa7Var.k.media.game.title;
                        } else if (xa7Var.D == 14) {
                            charSequence = ss6.p("🎧 ", xa7Var.B1(true), " - ", xa7Var.D1(true));
                        } else {
                            charSequence = xa7Var.v;
                            nm.z1(charSequence, xa7Var.b2, null);
                        }
                        CharSequence charSequence6 = charSequence;
                        charSequence3 = charSequence6;
                        if (xa7Var.k.media != null) {
                            charSequence3 = charSequence6;
                            if (!xa7Var.S3()) {
                                color = context.getResources().getColor(R.color.widget_action_text);
                                charSequence3 = charSequence6;
                            }
                        }
                    }
                } else {
                    String M0 = xa7Var.b4() ? ki6.M0(2131750383, null) : qzcVar2 != null ? n6f.k(qzcVar2, true).replace("\n", "") : "DELETED";
                    CharSequence charSequence7 = xa7Var.z;
                    try {
                        if (charSequence7 != null) {
                            String charSequence8 = charSequence7.toString();
                            if (charSequence8.length() > 150) {
                                charSequence8 = charSequence8.substring(0, yv7.f2);
                            }
                            if (xa7.Y4(xa7Var.k)) {
                                str2 = "📹 ";
                            } else if (xa7.e5(xa7Var.k)) {
                                str2 = "🎤 ";
                            } else if (!xa7Var.V3()) {
                                str2 = xa7.e4(xa7Var.k) ? "🖼 " : "📎 ";
                            }
                            valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", str2 + charSequence8.replace('\n', ' '), M0));
                        } else if (xa7Var.k.media == null || xa7Var.S3()) {
                            String str3 = xa7Var.k.message;
                            if (str3 != null) {
                                if (str3.length() > 150) {
                                    c = 0;
                                    str3 = str3.substring(0, yv7.f2);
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
                            TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                charSequence2 = ss6.o("📊 \u2068", ((TLRPC.TL_messageMediaPoll) messageMedia2).poll.question.text, "\u2069");
                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                charSequence2 = ss6.o("🎮 \u2068", messageMedia2.game.title, "\u2069");
                            } else {
                                if (xa7Var.D == 14) {
                                    c2 = 1;
                                    charSequence2 = h50.j("🎧 \u2068", xa7Var.B1(true), " - ", xa7Var.D1(true), "\u2069");
                                } else {
                                    c2 = 1;
                                    charSequence2 = xa7Var.v.toString();
                                }
                                c3 = ' ';
                                c4 = '\n';
                                String replace = charSequence2.replace(c4, c3);
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = replace;
                                objArr2[c2] = M0;
                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr2));
                                valueOf2.setSpan(new at4(aje.i9, null), M0.length() + 2, valueOf2.length(), 33);
                                spannableStringBuilder = valueOf2;
                                spannableStringBuilder.setSpan(new at4(aje.e9, null), 0, M0.length() + 1, 33);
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
                            valueOf22.setSpan(new at4(aje.i9, null), M0.length() + 2, valueOf22.length(), 33);
                            spannableStringBuilder = valueOf22;
                            spannableStringBuilder.setSpan(new at4(aje.e9, null), 0, M0.length() + 1, 33);
                            charSequence3 = spannableStringBuilder;
                        }
                        spannableStringBuilder.setSpan(new at4(aje.e9, null), 0, M0.length() + 1, 33);
                        charSequence3 = spannableStringBuilder;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        charSequence3 = spannableStringBuilder;
                    }
                    spannableStringBuilder = valueOf;
                }
            }
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, ki6.e1(xa7Var.k.date));
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_message, charSequence3.toString());
            remoteViews3.setTextColor(R.id.shortcut_widget_item_message, color);
        } else {
            if (yxbVar == null || (i2 = yxbVar.last_message_date) == 0) {
                remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, "");
            } else {
                remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, ki6.e1(i2));
            }
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_message, "");
        }
        if (yxbVar != null || (i4 = yxbVar.unread_count) <= 0) {
            i3 = 0;
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
        } else {
            i3 = 0;
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_badge, String.format("%d", Integer.valueOf(i4)));
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 0);
            if (gj7.w1(j5Var.a).t2(yxbVar.id, 0L, null)) {
                remoteViews3.setInt(R.id.shortcut_widget_item_badge, "setBackgroundResource", R.drawable.widget_badge_muted_background);
            } else {
                remoteViews3.setInt(R.id.shortcut_widget_item_badge, "setBackgroundResource", R.drawable.widget_badge_background);
            }
        }
        Bundle bundle222 = new Bundle();
        if (fj3.D(l.longValue())) {
            bundle222.putLong("userId", l.longValue());
        } else {
            bundle222.putLong("chatId", -l.longValue());
        }
        bundle222.putInt("currentAccount", j5Var.a);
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
        xo6 xo6Var = this.h;
        xo6Var.b();
        j5 j5Var = this.d;
        if (j5Var != null) {
            int i = j5Var.a;
            if (b6f.h(i).o()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                xo6 xo6Var2 = new xo6();
                xl7 b0 = xl7.b0(i);
                int i2 = this.c;
                xo6 xo6Var3 = this.g;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                b0.a.b(new el7(b0, i2, arrayList, 0, xo6Var3, xo6Var2, arrayList3, arrayList2, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (Exception e) {
                    b0.p(e, true);
                }
                gj7.w1(i).q4(arrayList2, true);
                gj7.w1(i).j4(arrayList3, true);
                xo6Var.b();
                int m = xo6Var2.m();
                for (int i3 = 0; i3 < m; i3++) {
                    xo6Var.k(xo6Var2.j(i3), new xa7(j5Var.a, (TLRPC.Message) xo6Var2.n(i3), (xo6) null, (xo6) null, false, true));
                }
            }
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
    }
}
