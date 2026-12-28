// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gy3 extends FrameLayout {
    public vf0 a;
    public vf0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final /* synthetic */ hy3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy3(hy3 hy3Var, Context context) {
        super(context);
        this.r = hy3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, nm.M(24.0f), 0, nm.M(24.0f));
        LinearLayout j = g59.j(context, 1);
        addView(j, nqh.e(-2, -2, 17));
        om1 om1Var = new om1(context);
        om1Var.setCustomText(ki6.M0(2131742215, null));
        j.addView(om1Var, nqh.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.widget_bg);
        j.addView(linearLayout, nqh.t(-2, -2, 17, 10, 0, 10, 0));
        hy3Var.d = new ImageView(context);
        int i2 = hy3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) hy3Var.getParentActivity().getLayoutInflater().inflate(R.layout.shortcut_widget_item, (ViewGroup) null);
                linearLayout.addView(this.n[i], nqh.o(-1, -2));
                i++;
            }
            linearLayout.addView(hy3Var.d, nqh.r(yv7.u3, yv7.p2, 17));
            hy3Var.d.setImageResource(R.drawable.chats_widget_preview);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) hy3Var.getParentActivity().getLayoutInflater().inflate(R.layout.contacts_widget_item, (ViewGroup) null);
                linearLayout.addView(this.n[i], nqh.o(yv7.p2, -2));
                i++;
            }
            linearLayout.addView(hy3Var.d, nqh.r(yv7.p2, yv7.p2, 17));
            hy3Var.d.setImageResource(R.drawable.contacts_widget_preview);
        }
        a();
        this.e = aje.Y0(context, R.drawable.greydivider_bottom, aje.V6);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:118|(1:120)(2:129|(1:131)(9:132|(1:134)(1:136)|135|122|123|124|125|99|100))|121|122|123|124|125|99|100) */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03b9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x03ba, code lost:
    
        tg4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0263, code lost:
    
        if ((r0 instanceof pbc) == false) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x018e A[Catch: all -> 0x01f0, TryCatch #0 {all -> 0x01f0, blocks: (B:212:0x013c, B:38:0x0151, B:41:0x0167, B:43:0x0172, B:44:0x0187, B:45:0x01dd, B:200:0x0178, B:202:0x017e, B:203:0x0182, B:204:0x018e, B:206:0x0199, B:207:0x01a7), top: B:211:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x05b8  */
    /* JADX WARN: Type inference failed for: r0v94, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v25, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v31, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v23, types: [org.telegram.tgnet.TLRPC$FileLocation] */
    /* JADX WARN: Type inference failed for: r7v49, types: [sd0] */
    /* JADX WARN: Type inference failed for: r7v56, types: [org.telegram.tgnet.TLRPC$FileLocation] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        ViewGroup[] viewGroupArr;
        yxb yxbVar;
        int i;
        tub O0;
        String str;
        TLRPC.FileLocation fileLocation;
        qzc qzcVar;
        Bitmap decodeFile;
        int i2;
        String format;
        sd0 sd0Var;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.FileLocation fileLocation2;
        ViewGroup[] viewGroupArr2;
        yxb yxbVar2;
        tub tubVar;
        qzc qzcVar2;
        tub tubVar2;
        String str2;
        ?? r7;
        Bitmap decodeFile2;
        xa7 xa7Var;
        tub O02;
        qzc qzcVar3;
        String str3;
        SpannableStringBuilder valueOf;
        String j;
        char c;
        ?? r13;
        String str4;
        String str5;
        sd0 sd0Var2;
        TLRPC.UserProfilePhoto userProfilePhoto2;
        ?? r72;
        hy3 hy3Var = this.r;
        ArrayList arrayList = hy3Var.e;
        int i3 = hy3Var.x;
        int i4 = 2131745828;
        int i5 = 2131745463;
        int i6 = 8;
        int i7 = 2;
        ?? r15 = 1;
        ViewGroup[] viewGroupArr3 = this.n;
        int i8 = 0;
        ?? r12 = 0;
        if (i3 == 0) {
            int i9 = 0;
            while (i9 < i7) {
                if (arrayList.isEmpty()) {
                    yxbVar2 = i9 < hy3Var.getMessagesController().I.size() ? (yxb) hy3Var.getMessagesController().I.get(i9) : r12;
                    viewGroupArr2 = viewGroupArr3;
                } else if (i9 < arrayList.size()) {
                    viewGroupArr2 = viewGroupArr3;
                    yxb yxbVar3 = (yxb) hy3Var.getMessagesController().W.f(((Long) arrayList.get(i9)).longValue());
                    if (yxbVar3 == null) {
                        yxbVar3 = new iyb();
                        yxbVar3.id = ((Long) arrayList.get(i9)).longValue();
                    }
                    yxbVar2 = yxbVar3;
                } else {
                    viewGroupArr2 = viewGroupArr3;
                    yxbVar2 = r12;
                }
                if (yxbVar2 == null) {
                    viewGroupArr2[i9].setVisibility(i6);
                } else {
                    viewGroupArr2[i9].setVisibility(i8);
                    if (fj3.D(yxbVar2.id)) {
                        qzcVar2 = hy3Var.getMessagesController().b2(Long.valueOf(yxbVar2.id));
                        if (qzcVar2 != null) {
                            String M0 = n6f.D(qzcVar2) ? ki6.M0(i5, r12) : n6f.B(qzcVar2) ? ki6.M0(i4, r12) : n6f.z(qzcVar2) ? ki6.M0(2131748970, r12) : hx2.m(i8, qzcVar2.first_name, qzcVar2.last_name);
                            if (n6f.B(qzcVar2) || n6f.D(qzcVar2) || (userProfilePhoto2 = qzcVar2.photo) == null || (r72 = userProfilePhoto2.photo_small) == 0 || r72.volume_id == 0 || r72.local_id == 0) {
                                str2 = M0;
                                tubVar = r12;
                                tubVar2 = tubVar;
                            } else {
                                tubVar2 = r72;
                                str2 = M0;
                                tubVar = r12;
                            }
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (tubVar2 == null) {
                                try {
                                    hy3Var.getFileLoader().getClass();
                                    decodeFile2 = BitmapFactory.decodeFile(og4.M(tubVar2, r12, r15, r15).toString());
                                } catch (Throwable th) {
                                    tg4.g(th, r15);
                                }
                            } else {
                                decodeFile2 = r12;
                            }
                            int M = nm.M(48.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(i8);
                            Canvas canvas = new Canvas(createBitmap);
                            if (decodeFile2 != null) {
                                if (qzcVar2 != null) {
                                    ?? sd0Var3 = new sd0(i8, qzcVar2);
                                    if (n6f.B(qzcVar2)) {
                                        sd0Var3.f(12);
                                        sd0Var2 = sd0Var3;
                                    } else {
                                        sd0Var2 = sd0Var3;
                                        if (n6f.D(qzcVar2)) {
                                            sd0Var3.f(r15);
                                            sd0Var2 = sd0Var3;
                                        }
                                    }
                                } else {
                                    sd0Var2 = new sd0(tubVar);
                                }
                                sd0Var2.setBounds(i8, i8, M, M);
                                sd0Var2.draw(canvas);
                            } else {
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader = new BitmapShader(decodeFile2, tileMode, tileMode);
                                if (this.f == null) {
                                    this.f = new Paint((int) r15);
                                    this.h = new RectF();
                                }
                                float width = M / decodeFile2.getWidth();
                                canvas.save();
                                canvas.scale(width, width);
                                this.f.setShader(bitmapShader);
                                this.h.set(0.0f, 0.0f, decodeFile2.getWidth(), decodeFile2.getHeight());
                                canvas.drawRoundRect(this.h, decodeFile2.getWidth(), decodeFile2.getHeight(), this.f);
                                canvas.restore();
                            }
                            canvas.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap);
                            ArrayList arrayList2 = (ArrayList) hy3Var.getMessagesController().X.f(yxbVar2.id);
                            xa7Var = (arrayList2 != null || arrayList2.size() <= 0) ? null : (xa7) arrayList2.get(0);
                            if (xa7Var == null) {
                                long d1 = xa7Var.d1();
                                if (d1 > 0) {
                                    qzcVar3 = hy3Var.getMessagesController().b2(Long.valueOf(d1));
                                    O02 = null;
                                } else {
                                    O02 = hy3Var.getMessagesController().O0(Long.valueOf(-d1));
                                    qzcVar3 = null;
                                }
                                int color = getContext().getResources().getColor(R.color.widget_text);
                                if (xa7Var.k instanceof TLRPC.TL_messageService) {
                                    if (pe2.T(tubVar)) {
                                        ibc ibcVar = xa7Var.k.action;
                                        str5 = "";
                                        if (!(ibcVar instanceof ycc)) {
                                            str5 = "";
                                        }
                                        color = getContext().getResources().getColor(R.color.widget_action_text);
                                        str4 = str5;
                                    }
                                    str5 = xa7Var.v;
                                    color = getContext().getResources().getColor(R.color.widget_action_text);
                                    str4 = str5;
                                } else if (tubVar == null || tubVar.id <= 0 || O02 != null || (pe2.T(tubVar) && !pe2.n0(tubVar))) {
                                    TLRPC.Message message = xa7Var.k;
                                    TLRPC.MessageMedia messageMedia = message.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                        str4 = ki6.M0(2131753900, null);
                                    } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (messageMedia.document instanceof TLRPC.TL_documentEmpty) && messageMedia.ttl_seconds != 0) {
                                        str4 = ki6.M0(2131753885, null);
                                    } else if (xa7Var.z != null) {
                                        str4 = (xa7.Y4(message) ? "📹 " : xa7.e5(xa7Var.k) ? "🎤 " : xa7Var.V3() ? "🎧 " : xa7.e4(xa7Var.k) ? "🖼 " : "📎 ") + ((Object) xa7Var.z);
                                    } else {
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            str3 = "📊 " + ((TLRPC.TL_messageMediaPoll) messageMedia).poll.question.text;
                                        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                                            str3 = "🎮 " + xa7Var.k.media.game.title;
                                        } else if (xa7Var.D == 14) {
                                            str3 = ss6.p("🎧 ", xa7Var.B1(true), " - ", xa7Var.D1(true));
                                        } else {
                                            ?? r0 = xa7Var.v;
                                            nm.z1(r0, xa7Var.b2, null);
                                            str3 = r0;
                                        }
                                        String str6 = str3;
                                        str4 = str6;
                                        if (xa7Var.k.media != null) {
                                            str4 = str6;
                                            if (!xa7Var.S3()) {
                                                color = getContext().getResources().getColor(R.color.widget_action_text);
                                                str4 = str6;
                                            }
                                        }
                                    }
                                } else {
                                    String M02 = xa7Var.b4() ? ki6.M0(2131750383, null) : qzcVar3 != null ? n6f.k(qzcVar3, r15).replace("\n", "") : "DELETED";
                                    CharSequence charSequence = xa7Var.z;
                                    boolean z = r15;
                                    try {
                                        if (charSequence != null) {
                                            String charSequence2 = charSequence.toString();
                                            if (charSequence2.length() > 150) {
                                                charSequence2 = charSequence2.substring(0, yv7.f2);
                                            }
                                            Object[] objArr = new Object[2];
                                            objArr[0] = (xa7.Y4(xa7Var.k) ? "📹 " : xa7.e5(xa7Var.k) ? "🎤 " : xa7Var.V3() ? "🎧 " : xa7.e4(xa7Var.k) ? "🖼 " : "📎 ") + charSequence2.replace('\n', ' ');
                                            objArr[z ? 1 : 0] = M02;
                                            valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr));
                                        } else if (xa7Var.k.media == null || xa7Var.S3()) {
                                            String str7 = xa7Var.k.message;
                                            if (str7 != null) {
                                                if (str7.length() > 150) {
                                                    str7 = str7.substring(0, yv7.f2);
                                                }
                                                valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", str7.replace('\n', ' ').trim(), M02));
                                            } else {
                                                valueOf = SpannableStringBuilder.valueOf("");
                                            }
                                        } else {
                                            color = getContext().getResources().getColor(R.color.widget_action_text);
                                            TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                j = ss6.o("📊 \u2068", ((TLRPC.TL_messageMediaPoll) messageMedia2).poll.question.text, "\u2069");
                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                j = ss6.o("🎮 \u2068", messageMedia2.game.title, "\u2069");
                                            } else {
                                                j = xa7Var.D == 14 ? h50.j("🎧 \u2068", xa7Var.B1(z), " - ", xa7Var.D1(z), "\u2069") : xa7Var.v.toString();
                                                c = ' ';
                                                Object[] objArr2 = new Object[2];
                                                objArr2[0] = j.replace('\n', c);
                                                objArr2[z ? 1 : 0] = M02;
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr2));
                                                valueOf2.setSpan(new at4(aje.i9, null), M02.length() + 2, valueOf2.length(), 33);
                                                r13 = valueOf2;
                                                r13.setSpan(new at4(aje.e9, null), 0, M02.length() + 1, 33);
                                                str4 = r13;
                                            }
                                            c = ' ';
                                            Object[] objArr22 = new Object[2];
                                            objArr22[0] = j.replace('\n', c);
                                            objArr22[z ? 1 : 0] = M02;
                                            SpannableStringBuilder valueOf22 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr22));
                                            valueOf22.setSpan(new at4(aje.i9, null), M02.length() + 2, valueOf22.length(), 33);
                                            r13 = valueOf22;
                                            r13.setSpan(new at4(aje.e9, null), 0, M02.length() + 1, 33);
                                            str4 = r13;
                                        }
                                        r13.setSpan(new at4(aje.e9, null), 0, M02.length() + 1, 33);
                                        str4 = r13;
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                        str4 = r13;
                                    }
                                    r13 = valueOf;
                                }
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText(ki6.e1(xa7Var.k.date));
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setText(str4.toString());
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setTextColor(color);
                            } else {
                                if (yxbVar2.last_message_date != 0) {
                                    ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText(ki6.e1(yxbVar2.last_message_date));
                                } else {
                                    ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText("");
                                }
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setText("");
                            }
                            if (yxbVar2.unread_count <= 0) {
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge)).setText(String.format("%d", Integer.valueOf(yxbVar2.unread_count)));
                                viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setVisibility(0);
                                if (hy3Var.getMessagesController().t2(yxbVar2.id, 0L, null)) {
                                    viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setBackgroundResource(R.drawable.widget_counter_muted);
                                } else {
                                    viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setBackgroundResource(R.drawable.widget_counter);
                                }
                            } else {
                                viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setVisibility(8);
                            }
                        } else {
                            tubVar = r12;
                            tubVar2 = tubVar;
                            str2 = "";
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (tubVar2 == null) {
                            }
                            int M2 = nm.M(48.0f);
                            Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                            createBitmap2.eraseColor(i8);
                            Canvas canvas2 = new Canvas(createBitmap2);
                            if (decodeFile2 != null) {
                            }
                            canvas2.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap2);
                            ArrayList arrayList22 = (ArrayList) hy3Var.getMessagesController().X.f(yxbVar2.id);
                            if (arrayList22 != null) {
                            }
                            if (xa7Var == null) {
                            }
                            if (yxbVar2.unread_count <= 0) {
                            }
                        }
                    } else {
                        tub O03 = hy3Var.getMessagesController().O0(Long.valueOf(-yxbVar2.id));
                        if (O03 != null) {
                            String str8 = O03.title;
                            TLRPC.ChatPhoto chatPhoto = O03.photo;
                            if (chatPhoto == null || (r7 = chatPhoto.photo_small) == 0 || r7.volume_id == 0 || r7.local_id == 0) {
                                str2 = str8;
                                tubVar2 = r12;
                                tubVar = O03;
                                qzcVar2 = tubVar2;
                            } else {
                                tubVar2 = r7;
                                str2 = str8;
                                tubVar = O03;
                                qzcVar2 = r12;
                            }
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (tubVar2 == null) {
                            }
                            int M22 = nm.M(48.0f);
                            Bitmap createBitmap22 = Bitmap.createBitmap(M22, M22, Bitmap.Config.ARGB_8888);
                            createBitmap22.eraseColor(i8);
                            Canvas canvas22 = new Canvas(createBitmap22);
                            if (decodeFile2 != null) {
                            }
                            canvas22.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap22);
                            ArrayList arrayList222 = (ArrayList) hy3Var.getMessagesController().X.f(yxbVar2.id);
                            if (arrayList222 != null) {
                            }
                            if (xa7Var == null) {
                            }
                            if (yxbVar2.unread_count <= 0) {
                            }
                        } else {
                            tubVar = O03;
                            qzcVar2 = r12;
                            tubVar2 = qzcVar2;
                            str2 = "";
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (tubVar2 == null) {
                            }
                            int M222 = nm.M(48.0f);
                            Bitmap createBitmap222 = Bitmap.createBitmap(M222, M222, Bitmap.Config.ARGB_8888);
                            createBitmap222.eraseColor(i8);
                            Canvas canvas222 = new Canvas(createBitmap222);
                            if (decodeFile2 != null) {
                            }
                            canvas222.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap222);
                            ArrayList arrayList2222 = (ArrayList) hy3Var.getMessagesController().X.f(yxbVar2.id);
                            if (arrayList2222 != null) {
                            }
                            if (xa7Var == null) {
                            }
                            if (yxbVar2.unread_count <= 0) {
                            }
                        }
                    }
                }
                i9++;
                viewGroupArr3 = viewGroupArr2;
                i4 = 2131745828;
                i5 = 2131745463;
                i8 = 0;
                r12 = 0;
                i6 = 8;
                i7 = 2;
                r15 = 1;
            }
            viewGroupArr = viewGroupArr3;
            viewGroupArr[i8].findViewById(R.id.shortcut_widget_item_divider).setVisibility(viewGroupArr[1].getVisibility());
            viewGroupArr[1].findViewById(R.id.shortcut_widget_item_divider).setVisibility(8);
        } else {
            viewGroupArr = viewGroupArr3;
            if (i3 == 1) {
                int i10 = 0;
                while (true) {
                    if (i10 >= 2) {
                        break;
                    }
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        int i13 = (i10 << 1) + i11;
                        if (arrayList.isEmpty()) {
                            if (i13 < hy3Var.getMediaDataController().m1.size()) {
                                long j2 = ((tsc) hy3Var.getMediaDataController().m1.get(i13)).peer.user_id;
                                yxb yxbVar4 = (yxb) hy3Var.getMessagesController().W.f(j2);
                                if (yxbVar4 == null) {
                                    yxbVar4 = new iyb();
                                    yxbVar4.id = j2;
                                }
                                yxbVar = yxbVar4;
                            }
                            yxbVar = null;
                        } else {
                            if (i13 < arrayList.size()) {
                                yxbVar = (yxb) hy3Var.getMessagesController().W.f(((Long) arrayList.get(i13)).longValue());
                                if (yxbVar == null) {
                                    yxbVar = new iyb();
                                    yxbVar.id = ((Long) arrayList.get(i13)).longValue();
                                }
                            }
                            yxbVar = null;
                        }
                        int i14 = R.id.contacts_widget_item2;
                        if (yxbVar == null) {
                            ViewGroup viewGroup = viewGroupArr[i10];
                            if (i11 == 0) {
                                i14 = R.id.contacts_widget_item1;
                            }
                            viewGroup.findViewById(i14).setVisibility(4);
                            if (i13 == 0 || i13 == 2) {
                                viewGroupArr[i10].setVisibility(8);
                            }
                            i = i10;
                        } else {
                            ViewGroup viewGroup2 = viewGroupArr[i10];
                            if (i11 == 0) {
                                i14 = R.id.contacts_widget_item1;
                            }
                            viewGroup2.findViewById(i14).setVisibility(0);
                            if (i13 == 0 || i13 == 2) {
                                viewGroupArr[i10].setVisibility(0);
                            }
                            if (fj3.D(yxbVar.id)) {
                                qzc b2 = hy3Var.getMessagesController().b2(Long.valueOf(yxbVar.id));
                                str = n6f.D(b2) ? ki6.M0(2131745463, null) : n6f.B(b2) ? ki6.M0(2131745828, null) : n6f.z(b2) ? ki6.M0(2131748970, null) : n6f.k(b2, true);
                                if (n6f.B(b2) || n6f.D(b2) || b2 == null || (userProfilePhoto = b2.photo) == null || (fileLocation2 = userProfilePhoto.photo_small) == null) {
                                    i = i10;
                                } else {
                                    i = i10;
                                    if (fileLocation2.volume_id != 0 && fileLocation2.local_id != 0) {
                                        qzcVar = b2;
                                        fileLocation = fileLocation2;
                                        O0 = null;
                                    }
                                }
                                qzcVar = b2;
                                O0 = null;
                                fileLocation = null;
                            } else {
                                i = i10;
                                O0 = hy3Var.getMessagesController().O0(Long.valueOf(-yxbVar.id));
                                str = O0.title;
                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                if (chatPhoto2 == null || (fileLocation = chatPhoto2.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                                    fileLocation = null;
                                }
                                qzcVar = null;
                            }
                            ((TextView) viewGroupArr[i].findViewById(i11 == 0 ? R.id.contacts_widget_item_text1 : R.id.contacts_widget_item_text2)).setText(str);
                            if (fileLocation != null) {
                                try {
                                    hy3Var.getFileLoader().getClass();
                                    decodeFile = BitmapFactory.decodeFile(og4.M(fileLocation, null, true, true).toString());
                                } catch (Throwable th2) {
                                    i2 = 1;
                                    tg4.g(th2, true);
                                }
                            } else {
                                decodeFile = null;
                            }
                            int M3 = nm.M(48.0f);
                            Bitmap createBitmap3 = Bitmap.createBitmap(M3, M3, Bitmap.Config.ARGB_8888);
                            createBitmap3.eraseColor(0);
                            Canvas canvas3 = new Canvas(createBitmap3);
                            if (decodeFile == null) {
                                if (qzcVar != null) {
                                    sd0Var = new sd0(0, qzcVar);
                                    if (n6f.B(qzcVar)) {
                                        sd0Var.f(12);
                                    } else if (n6f.D(qzcVar)) {
                                        sd0Var.f(1);
                                    }
                                } else {
                                    sd0Var = new sd0(O0);
                                }
                                sd0Var.setBounds(0, 0, M3, M3);
                                sd0Var.draw(canvas3);
                            } else {
                                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader2 = new BitmapShader(decodeFile, tileMode2, tileMode2);
                                float width2 = M3 / decodeFile.getWidth();
                                canvas3.save();
                                canvas3.scale(width2, width2);
                                this.f.setShader(bitmapShader2);
                                this.h.set(0.0f, 0.0f, decodeFile.getWidth(), decodeFile.getHeight());
                                canvas3.drawRoundRect(this.h, decodeFile.getWidth(), decodeFile.getHeight(), this.f);
                                canvas3.restore();
                            }
                            canvas3.setBitmap(null);
                            ((ImageView) viewGroupArr[i].findViewById(i11 == 0 ? R.id.contacts_widget_item_avatar1 : R.id.contacts_widget_item_avatar2)).setImageBitmap(createBitmap3);
                            i2 = 1;
                            int i15 = yxbVar.unread_count;
                            int i16 = R.id.contacts_widget_item_badge_bg2;
                            if (i15 > 0) {
                                if (i15 > 99) {
                                    Object[] objArr3 = new Object[i2];
                                    objArr3[0] = 99;
                                    format = String.format("%d+", objArr3);
                                } else {
                                    Object[] objArr4 = new Object[i2];
                                    objArr4[0] = Integer.valueOf(i15);
                                    format = String.format("%d", objArr4);
                                }
                                ((TextView) viewGroupArr[i].findViewById(i11 == 0 ? R.id.contacts_widget_item_badge1 : R.id.contacts_widget_item_badge2)).setText(format);
                                ViewGroup viewGroup3 = viewGroupArr[i];
                                if (i11 == 0) {
                                    i16 = R.id.contacts_widget_item_badge_bg1;
                                }
                                viewGroup3.findViewById(i16).setVisibility(0);
                            } else {
                                ViewGroup viewGroup4 = viewGroupArr[i];
                                if (i11 == 0) {
                                    i16 = R.id.contacts_widget_item_badge_bg1;
                                }
                                viewGroup4.findViewById(i16).setVisibility(8);
                            }
                        }
                        i11++;
                        i10 = i;
                    }
                    i10++;
                }
            }
        }
        int visibility = viewGroupArr[0].getVisibility();
        ImageView imageView = hy3Var.d;
        if (visibility == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vf0 vf0Var = this.a;
        if (vf0Var != null) {
            vf0Var.dispose();
            this.a = null;
        }
        vf0 vf0Var2 = this.b;
        if (vf0Var2 != null) {
            vf0Var2.dispose();
            this.b = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        jr5 jr5Var;
        vf0 vf0Var;
        jr5 jr5Var2;
        Drawable r0 = aje.r0();
        if (r0 != this.c && r0 != null) {
            if (aje.g1()) {
                this.d = this.c;
                this.b = this.a;
            } else {
                vf0 vf0Var2 = this.a;
                if (vf0Var2 != null) {
                    vf0Var2.dispose();
                    this.a = null;
                }
            }
            this.c = r0;
        }
        hy3 hy3Var = this.r;
        jr5Var = ((e) hy3Var).parentLayout;
        float themeAnimationValue = jr5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2) {
            Drawable drawable = i == 0 ? this.d : this.c;
            if (drawable != null) {
                if (i == 1 && this.d != null) {
                    jr5Var2 = ((e) hy3Var).parentLayout;
                    if (jr5Var2 != null) {
                        drawable.setAlpha((int) (255.0f * themeAnimationValue));
                        if (!(drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof wn7)) {
                            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            if (drawable instanceof wf0) {
                                drawable.draw(canvas);
                            } else {
                                this.a = ((wf0) drawable).b(canvas, this);
                            }
                        } else if (drawable instanceof BitmapDrawable) {
                            if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                                canvas.save();
                                float f = 2.0f / nm.p;
                                canvas.scale(f, f);
                                drawable.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                            } else {
                                int measuredHeight = getMeasuredHeight();
                                float max = Math.max(getMeasuredWidth() / drawable.getIntrinsicWidth(), measuredHeight / drawable.getIntrinsicHeight());
                                int ceil = (int) Math.ceil(drawable.getIntrinsicWidth() * max);
                                int ceil2 = (int) Math.ceil(drawable.getIntrinsicHeight() * max);
                                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                                int i2 = (measuredHeight - ceil2) / 2;
                                canvas.save();
                                canvas.clipRect(0, 0, ceil, getMeasuredHeight());
                                drawable.setBounds(measuredWidth, i2, ceil + measuredWidth, ceil2 + i2);
                            }
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                        if (i == 0 && this.d != null && themeAnimationValue >= 1.0f) {
                            vf0Var = this.b;
                            if (vf0Var != null) {
                                vf0Var.dispose();
                                this.b = null;
                            }
                            this.d = null;
                            invalidate();
                        }
                    }
                }
                drawable.setAlpha(yv7.d4);
                if (drawable instanceof ColorDrawable) {
                }
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                if (drawable instanceof wf0) {
                }
                if (i == 0) {
                    vf0Var = this.b;
                    if (vf0Var != null) {
                    }
                    this.d = null;
                    invalidate();
                }
            }
            i++;
        }
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        Drawable drawable2 = this.e;
        drawable2.setBounds(0, 0, measuredWidth2, measuredHeight2);
        drawable2.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(264.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }
}
