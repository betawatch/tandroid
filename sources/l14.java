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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l14 extends FrameLayout {
    public rg0 a;
    public rg0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final /* synthetic */ m14 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l14(m14 m14Var, Context context) {
        super(context);
        this.r = m14Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, cn.M(24.0f), 0, cn.M(24.0f));
        LinearLayout j = hd9.j(context, 1);
        addView(j, eff.e(-2, -2, 17));
        do1 do1Var = new do1(context);
        do1Var.setCustomText(uo6.M0(2131742215, null));
        j.addView(do1Var, eff.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.widget_bg);
        j.addView(linearLayout, eff.t(-2, -2, 17, 10, 0, 10, 0));
        m14Var.d = new ImageView(context);
        int i2 = m14Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) m14Var.getParentActivity().getLayoutInflater().inflate(R.layout.shortcut_widget_item, (ViewGroup) null);
                linearLayout.addView(this.n[i], eff.o(-1, -2));
                i++;
            }
            linearLayout.addView(m14Var.d, eff.r(v28.u3, v28.p2, 17));
            m14Var.d.setImageResource(R.drawable.chats_widget_preview);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) m14Var.getParentActivity().getLayoutInflater().inflate(R.layout.contacts_widget_item, (ViewGroup) null);
                linearLayout.addView(this.n[i], eff.o(v28.p2, -2));
                i++;
            }
            linearLayout.addView(m14Var.d, eff.r(v28.p2, v28.p2, 17));
            m14Var.d.setImageResource(R.drawable.contacts_widget_preview);
        }
        a();
        this.e = d7c.Y0(context, R.drawable.greydivider_bottom, d7c.V6);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:118|(1:120)(2:129|(1:131)(9:132|(1:134)(1:136)|135|122|123|124|125|99|100))|121|122|123|124|125|99|100) */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03b9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x03ba, code lost:
    
        rk4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0263, code lost:
    
        if ((r0 instanceof org.telegram.tgnet.TLRPC.TL_messageActionChannelMigrateFrom) == false) goto L107;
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
    /* JADX WARN: Type inference failed for: r7v49, types: [le0] */
    /* JADX WARN: Type inference failed for: r7v56, types: [org.telegram.tgnet.TLRPC$FileLocation] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        ViewGroup[] viewGroupArr;
        TLRPC.Dialog dialog;
        int i;
        TLRPC.Chat O0;
        String str;
        TLRPC.FileLocation fileLocation;
        TLRPC.User user;
        Bitmap decodeFile;
        int i2;
        String format;
        le0 le0Var;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.FileLocation fileLocation2;
        ViewGroup[] viewGroupArr2;
        TLRPC.Dialog dialog2;
        TLRPC.Chat chat;
        TLRPC.User user2;
        TLRPC.Chat chat2;
        String str2;
        ?? r7;
        Bitmap decodeFile2;
        qh7 qh7Var;
        TLRPC.Chat O02;
        TLRPC.User user3;
        String str3;
        SpannableStringBuilder valueOf;
        String j;
        char c;
        ?? r13;
        String str4;
        String str5;
        le0 le0Var2;
        TLRPC.UserProfilePhoto userProfilePhoto2;
        ?? r72;
        m14 m14Var = this.r;
        ArrayList arrayList = m14Var.e;
        int i3 = m14Var.x;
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
                    dialog2 = i9 < m14Var.getMessagesController().I.size() ? (TLRPC.Dialog) m14Var.getMessagesController().I.get(i9) : r12;
                    viewGroupArr2 = viewGroupArr3;
                } else if (i9 < arrayList.size()) {
                    viewGroupArr2 = viewGroupArr3;
                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) m14Var.getMessagesController().W.f(((Long) arrayList.get(i9)).longValue());
                    if (dialog3 == null) {
                        dialog3 = new TLRPC.TL_dialog();
                        dialog3.id = ((Long) arrayList.get(i9)).longValue();
                    }
                    dialog2 = dialog3;
                } else {
                    viewGroupArr2 = viewGroupArr3;
                    dialog2 = r12;
                }
                if (dialog2 == null) {
                    viewGroupArr2[i9].setVisibility(i6);
                } else {
                    viewGroupArr2[i9].setVisibility(i8);
                    if (im3.D(dialog2.id)) {
                        user2 = m14Var.getMessagesController().b2(Long.valueOf(dialog2.id));
                        if (user2 != null) {
                            String M0 = lvc.D(user2) ? uo6.M0(i5, r12) : lvc.B(user2) ? uo6.M0(i4, r12) : lvc.z(user2) ? uo6.M0(2131748970, r12) : h03.m(i8, user2.first_name, user2.last_name);
                            if (lvc.B(user2) || lvc.D(user2) || (userProfilePhoto2 = user2.photo) == null || (r72 = userProfilePhoto2.photo_small) == 0 || r72.volume_id == 0 || r72.local_id == 0) {
                                str2 = M0;
                                chat = r12;
                                chat2 = chat;
                            } else {
                                chat2 = r72;
                                str2 = M0;
                                chat = r12;
                            }
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                                try {
                                    m14Var.getFileLoader().getClass();
                                    decodeFile2 = BitmapFactory.decodeFile(mk4.M(chat2, r12, r15, r15).toString());
                                } catch (Throwable th) {
                                    rk4.g(th, r15);
                                }
                            } else {
                                decodeFile2 = r12;
                            }
                            int M = cn.M(48.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(i8);
                            Canvas canvas = new Canvas(createBitmap);
                            if (decodeFile2 != null) {
                                if (user2 != null) {
                                    ?? le0Var3 = new le0(i8, user2);
                                    if (lvc.B(user2)) {
                                        le0Var3.f(12);
                                        le0Var2 = le0Var3;
                                    } else {
                                        le0Var2 = le0Var3;
                                        if (lvc.D(user2)) {
                                            le0Var3.f(r15);
                                            le0Var2 = le0Var3;
                                        }
                                    }
                                } else {
                                    le0Var2 = new le0(chat);
                                }
                                le0Var2.setBounds(i8, i8, M, M);
                                le0Var2.draw(canvas);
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
                            ArrayList arrayList2 = (ArrayList) m14Var.getMessagesController().X.f(dialog2.id);
                            qh7Var = (arrayList2 != null || arrayList2.size() <= 0) ? null : (qh7) arrayList2.get(0);
                            if (qh7Var == null) {
                                long d1 = qh7Var.d1();
                                if (d1 > 0) {
                                    user3 = m14Var.getMessagesController().b2(Long.valueOf(d1));
                                    O02 = null;
                                } else {
                                    O02 = m14Var.getMessagesController().O0(Long.valueOf(-d1));
                                    user3 = null;
                                }
                                int color = getContext().getResources().getColor(R.color.widget_text);
                                if (qh7Var.k instanceof TLRPC.TL_messageService) {
                                    if (fh2.T(chat)) {
                                        TLRPC.MessageAction messageAction = qh7Var.k.action;
                                        str5 = "";
                                        if (!(messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                                            str5 = "";
                                        }
                                        color = getContext().getResources().getColor(R.color.widget_action_text);
                                        str4 = str5;
                                    }
                                    str5 = qh7Var.v;
                                    color = getContext().getResources().getColor(R.color.widget_action_text);
                                    str4 = str5;
                                } else if (chat == null || chat.id <= 0 || O02 != null || (fh2.T(chat) && !fh2.n0(chat))) {
                                    TLRPC.Message message = qh7Var.k;
                                    TLRPC.MessageMedia messageMedia = message.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                        str4 = uo6.M0(2131753900, null);
                                    } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (messageMedia.document instanceof TLRPC.TL_documentEmpty) && messageMedia.ttl_seconds != 0) {
                                        str4 = uo6.M0(2131753885, null);
                                    } else if (qh7Var.z != null) {
                                        str4 = (qh7.X4(message) ? "📹 " : qh7.d5(qh7Var.k) ? "🎤 " : qh7Var.U3() ? "🎧 " : qh7.d4(qh7Var.k) ? "🖼 " : "📎 ") + ((Object) qh7Var.z);
                                    } else {
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            str3 = "📊 " + ((TLRPC.TL_messageMediaPoll) messageMedia).poll.question.text;
                                        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                                            str3 = "🎮 " + qh7Var.k.media.game.title;
                                        } else if (qh7Var.D == 14) {
                                            str3 = jz6.o("🎧 ", qh7Var.A1(true), " - ", qh7Var.C1(true));
                                        } else {
                                            ?? r0 = qh7Var.v;
                                            cn.z1(r0, qh7Var.b2, null);
                                            str3 = r0;
                                        }
                                        String str6 = str3;
                                        str4 = str6;
                                        if (qh7Var.k.media != null) {
                                            str4 = str6;
                                            if (!qh7Var.R3()) {
                                                color = getContext().getResources().getColor(R.color.widget_action_text);
                                                str4 = str6;
                                            }
                                        }
                                    }
                                } else {
                                    String M02 = qh7Var.a4() ? uo6.M0(2131750383, null) : user3 != null ? lvc.k(user3, r15).replace("\n", "") : "DELETED";
                                    CharSequence charSequence = qh7Var.z;
                                    boolean z = r15;
                                    try {
                                        if (charSequence != null) {
                                            String charSequence2 = charSequence.toString();
                                            if (charSequence2.length() > 150) {
                                                charSequence2 = charSequence2.substring(0, v28.f2);
                                            }
                                            Object[] objArr = new Object[2];
                                            objArr[0] = (qh7.X4(qh7Var.k) ? "📹 " : qh7.d5(qh7Var.k) ? "🎤 " : qh7Var.U3() ? "🎧 " : qh7.d4(qh7Var.k) ? "🖼 " : "📎 ") + charSequence2.replace('\n', ' ');
                                            objArr[z ? 1 : 0] = M02;
                                            valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr));
                                        } else if (qh7Var.k.media == null || qh7Var.R3()) {
                                            String str7 = qh7Var.k.message;
                                            if (str7 != null) {
                                                if (str7.length() > 150) {
                                                    str7 = str7.substring(0, v28.f2);
                                                }
                                                valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", str7.replace('\n', ' ').trim(), M02));
                                            } else {
                                                valueOf = SpannableStringBuilder.valueOf("");
                                            }
                                        } else {
                                            color = getContext().getResources().getColor(R.color.widget_action_text);
                                            TLRPC.MessageMedia messageMedia2 = qh7Var.k.media;
                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                j = jz6.n("📊 \u2068", ((TLRPC.TL_messageMediaPoll) messageMedia2).poll.question.text, "\u2069");
                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                j = jz6.n("🎮 \u2068", messageMedia2.game.title, "\u2069");
                                            } else {
                                                j = qh7Var.D == 14 ? y50.j("🎧 \u2068", qh7Var.A1(z), " - ", qh7Var.C1(z), "\u2069") : qh7Var.v.toString();
                                                c = ' ';
                                                Object[] objArr2 = new Object[2];
                                                objArr2[0] = j.replace('\n', c);
                                                objArr2[z ? 1 : 0] = M02;
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr2));
                                                valueOf2.setSpan(new dx4(d7c.i9, null), M02.length() + 2, valueOf2.length(), 33);
                                                r13 = valueOf2;
                                                r13.setSpan(new dx4(d7c.e9, null), 0, M02.length() + 1, 33);
                                                str4 = r13;
                                            }
                                            c = ' ';
                                            Object[] objArr22 = new Object[2];
                                            objArr22[0] = j.replace('\n', c);
                                            objArr22[z ? 1 : 0] = M02;
                                            SpannableStringBuilder valueOf22 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr22));
                                            valueOf22.setSpan(new dx4(d7c.i9, null), M02.length() + 2, valueOf22.length(), 33);
                                            r13 = valueOf22;
                                            r13.setSpan(new dx4(d7c.e9, null), 0, M02.length() + 1, 33);
                                            str4 = r13;
                                        }
                                        r13.setSpan(new dx4(d7c.e9, null), 0, M02.length() + 1, 33);
                                        str4 = r13;
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        str4 = r13;
                                    }
                                    r13 = valueOf;
                                }
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText(uo6.e1(qh7Var.k.date));
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setText(str4.toString());
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setTextColor(color);
                            } else {
                                if (dialog2.last_message_date != 0) {
                                    ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText(uo6.e1(dialog2.last_message_date));
                                } else {
                                    ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText("");
                                }
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setText("");
                            }
                            if (dialog2.unread_count <= 0) {
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge)).setText(String.format("%d", Integer.valueOf(dialog2.unread_count)));
                                viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setVisibility(0);
                                if (m14Var.getMessagesController().t2(dialog2.id, 0L, null)) {
                                    viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setBackgroundResource(R.drawable.widget_counter_muted);
                                } else {
                                    viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setBackgroundResource(R.drawable.widget_counter);
                                }
                            } else {
                                viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setVisibility(8);
                            }
                        } else {
                            chat = r12;
                            chat2 = chat;
                            str2 = "";
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                            }
                            int M2 = cn.M(48.0f);
                            Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                            createBitmap2.eraseColor(i8);
                            Canvas canvas2 = new Canvas(createBitmap2);
                            if (decodeFile2 != null) {
                            }
                            canvas2.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap2);
                            ArrayList arrayList22 = (ArrayList) m14Var.getMessagesController().X.f(dialog2.id);
                            if (arrayList22 != null) {
                            }
                            if (qh7Var == null) {
                            }
                            if (dialog2.unread_count <= 0) {
                            }
                        }
                    } else {
                        TLRPC.Chat O03 = m14Var.getMessagesController().O0(Long.valueOf(-dialog2.id));
                        if (O03 != null) {
                            String str8 = O03.title;
                            TLRPC.ChatPhoto chatPhoto = O03.photo;
                            if (chatPhoto == null || (r7 = chatPhoto.photo_small) == 0 || r7.volume_id == 0 || r7.local_id == 0) {
                                str2 = str8;
                                chat2 = r12;
                                chat = O03;
                                user2 = chat2;
                            } else {
                                chat2 = r7;
                                str2 = str8;
                                chat = O03;
                                user2 = r12;
                            }
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                            }
                            int M22 = cn.M(48.0f);
                            Bitmap createBitmap22 = Bitmap.createBitmap(M22, M22, Bitmap.Config.ARGB_8888);
                            createBitmap22.eraseColor(i8);
                            Canvas canvas22 = new Canvas(createBitmap22);
                            if (decodeFile2 != null) {
                            }
                            canvas22.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap22);
                            ArrayList arrayList222 = (ArrayList) m14Var.getMessagesController().X.f(dialog2.id);
                            if (arrayList222 != null) {
                            }
                            if (qh7Var == null) {
                            }
                            if (dialog2.unread_count <= 0) {
                            }
                        } else {
                            chat = O03;
                            user2 = r12;
                            chat2 = user2;
                            str2 = "";
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                            }
                            int M222 = cn.M(48.0f);
                            Bitmap createBitmap222 = Bitmap.createBitmap(M222, M222, Bitmap.Config.ARGB_8888);
                            createBitmap222.eraseColor(i8);
                            Canvas canvas222 = new Canvas(createBitmap222);
                            if (decodeFile2 != null) {
                            }
                            canvas222.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap222);
                            ArrayList arrayList2222 = (ArrayList) m14Var.getMessagesController().X.f(dialog2.id);
                            if (arrayList2222 != null) {
                            }
                            if (qh7Var == null) {
                            }
                            if (dialog2.unread_count <= 0) {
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
                            if (i13 < m14Var.getMediaDataController().m1.size()) {
                                long j2 = ((TLRPC.TL_topPeer) m14Var.getMediaDataController().m1.get(i13)).peer.user_id;
                                TLRPC.Dialog dialog4 = (TLRPC.Dialog) m14Var.getMessagesController().W.f(j2);
                                if (dialog4 == null) {
                                    dialog4 = new TLRPC.TL_dialog();
                                    dialog4.id = j2;
                                }
                                dialog = dialog4;
                            }
                            dialog = null;
                        } else {
                            if (i13 < arrayList.size()) {
                                dialog = (TLRPC.Dialog) m14Var.getMessagesController().W.f(((Long) arrayList.get(i13)).longValue());
                                if (dialog == null) {
                                    dialog = new TLRPC.TL_dialog();
                                    dialog.id = ((Long) arrayList.get(i13)).longValue();
                                }
                            }
                            dialog = null;
                        }
                        int i14 = R.id.contacts_widget_item2;
                        if (dialog == null) {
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
                            if (im3.D(dialog.id)) {
                                TLRPC.User b2 = m14Var.getMessagesController().b2(Long.valueOf(dialog.id));
                                str = lvc.D(b2) ? uo6.M0(2131745463, null) : lvc.B(b2) ? uo6.M0(2131745828, null) : lvc.z(b2) ? uo6.M0(2131748970, null) : lvc.k(b2, true);
                                if (lvc.B(b2) || lvc.D(b2) || b2 == null || (userProfilePhoto = b2.photo) == null || (fileLocation2 = userProfilePhoto.photo_small) == null) {
                                    i = i10;
                                } else {
                                    i = i10;
                                    if (fileLocation2.volume_id != 0 && fileLocation2.local_id != 0) {
                                        user = b2;
                                        fileLocation = fileLocation2;
                                        O0 = null;
                                    }
                                }
                                user = b2;
                                O0 = null;
                                fileLocation = null;
                            } else {
                                i = i10;
                                O0 = m14Var.getMessagesController().O0(Long.valueOf(-dialog.id));
                                str = O0.title;
                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                if (chatPhoto2 == null || (fileLocation = chatPhoto2.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                                    fileLocation = null;
                                }
                                user = null;
                            }
                            ((TextView) viewGroupArr[i].findViewById(i11 == 0 ? R.id.contacts_widget_item_text1 : R.id.contacts_widget_item_text2)).setText(str);
                            if (fileLocation != null) {
                                try {
                                    m14Var.getFileLoader().getClass();
                                    decodeFile = BitmapFactory.decodeFile(mk4.M(fileLocation, null, true, true).toString());
                                } catch (Throwable th2) {
                                    i2 = 1;
                                    rk4.g(th2, true);
                                }
                            } else {
                                decodeFile = null;
                            }
                            int M3 = cn.M(48.0f);
                            Bitmap createBitmap3 = Bitmap.createBitmap(M3, M3, Bitmap.Config.ARGB_8888);
                            createBitmap3.eraseColor(0);
                            Canvas canvas3 = new Canvas(createBitmap3);
                            if (decodeFile == null) {
                                if (user != null) {
                                    le0Var = new le0(0, user);
                                    if (lvc.B(user)) {
                                        le0Var.f(12);
                                    } else if (lvc.D(user)) {
                                        le0Var.f(1);
                                    }
                                } else {
                                    le0Var = new le0(O0);
                                }
                                le0Var.setBounds(0, 0, M3, M3);
                                le0Var.draw(canvas3);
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
                            int i15 = dialog.unread_count;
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
        ImageView imageView = m14Var.d;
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
        rg0 rg0Var = this.a;
        if (rg0Var != null) {
            rg0Var.dispose();
            this.a = null;
        }
        rg0 rg0Var2 = this.b;
        if (rg0Var2 != null) {
            rg0Var2.dispose();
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
        dx5 dx5Var;
        rg0 rg0Var;
        dx5 dx5Var2;
        Drawable r0 = d7c.r0();
        if (r0 != this.c && r0 != null) {
            if (d7c.g1()) {
                this.d = this.c;
                this.b = this.a;
            } else {
                rg0 rg0Var2 = this.a;
                if (rg0Var2 != null) {
                    rg0Var2.dispose();
                    this.a = null;
                }
            }
            this.c = r0;
        }
        m14 m14Var = this.r;
        dx5Var = ((e) m14Var).parentLayout;
        float themeAnimationValue = dx5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2) {
            Drawable drawable = i == 0 ? this.d : this.c;
            if (drawable != null) {
                if (i == 1 && this.d != null) {
                    dx5Var2 = ((e) m14Var).parentLayout;
                    if (dx5Var2 != null) {
                        drawable.setAlpha((int) (255.0f * themeAnimationValue));
                        if (!(drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof pu7)) {
                            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            if (drawable instanceof sg0) {
                                drawable.draw(canvas);
                            } else {
                                this.a = ((sg0) drawable).b(canvas, this);
                            }
                        } else if (drawable instanceof BitmapDrawable) {
                            if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                                canvas.save();
                                float f = 2.0f / cn.p;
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
                            rg0Var = this.b;
                            if (rg0Var != null) {
                                rg0Var.dispose();
                                this.b = null;
                            }
                            this.d = null;
                            invalidate();
                        }
                    }
                }
                drawable.setAlpha(v28.d4);
                if (drawable instanceof ColorDrawable) {
                }
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                if (drawable instanceof sg0) {
                }
                if (i == 0) {
                    rg0Var = this.b;
                    if (rg0Var != null) {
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(264.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }
}
