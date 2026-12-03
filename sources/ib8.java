// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ib8 extends f9 {
    public boolean c;
    public final /* synthetic */ x73 d;
    public final /* synthetic */ hib e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ mb8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ ob8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib8(ob8 ob8Var, Context context, x73 x73Var, x73 x73Var2, hib hibVar, boolean z, boolean z2, boolean z3, Context context2, mb8 mb8Var, boolean[] zArr) {
        super(context, x73Var, true);
        this.x = ob8Var;
        this.d = x73Var2;
        this.e = hibVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = mb8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x08fc, code lost:
    
        if (r2.bot_can_edit != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0927, code lost:
    
        if (r2.delete_stories != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0931, code lost:
    
        if (r0.delete_stories != false) goto L342;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0aff  */
    /* JADX WARN: Type inference failed for: r1v145, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v4 */
    @Override // f9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        x73 x73Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        nb8 nb8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        x73 x73Var2;
        x73 x73Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final ib8 ib8Var;
        x73 x73Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        x73 x73Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        yd6 yd6Var;
        TLRPC.GroupCall groupCall;
        yd6 yd6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        x73 x73Var6;
        Context context;
        ArrayList arrayList2;
        TLObject tLObject;
        wdb wdbVar;
        pm[] pmVarArr;
        x73 x73Var7;
        Context context2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet j1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet j12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        x73 x73Var8;
        x73 x73Var9;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str4;
        int i5;
        TLRPC.Chat chat2;
        long j;
        boolean z;
        TLRPC.User user2;
        boolean z2;
        boolean z3;
        ob8 ob8Var = this.x;
        x73 x73Var10 = ob8Var.v0;
        nb8 nb8Var2 = ob8Var.I1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final hib hibVar = this.e;
        final x73 x73Var11 = this.d;
        if (z4 || nb8Var2.b != null) {
            TL_stories.StoryItem storyItem4 = nb8Var2.a;
            if (nb8Var2.b != null) {
                storyItem = storyItem4;
                x73Var = x73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, qf6.M0(2131752562, null), false, x73Var11).setOnClickListener(new db8(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                x73Var = x73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(ob8Var.w1 || ob8Var.M1.g(ob8Var.v1)) || nb8Var2.f || (storyItem2 = nb8Var2.a) == null) {
                nb8Var = nb8Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                dy5 dy5Var = new dy5(actionBarPopupWindow$ActionBarPopupWindowLayout2, x73Var);
                dy5Var.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new dy2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                dy5Var.k();
                nb8Var = nb8Var2;
                mbb A = ob8Var.getStoriesController().A(ob8Var.v1, true);
                mbb A2 = ob8Var.M1.A(ob8Var.v1, false);
                boolean z5 = A2 != null && A2.a();
                x73 x73Var12 = x73Var;
                x73Var = x73Var12;
                dy5.e(dy5Var, A, hashSet, z5, new bb8(this, x73Var, storyItem2), new jv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) x73Var12, (byte) 15));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(dy5Var.G);
                a8 a8Var = new a8(0, x73Var, ob8Var.getContext(), false, false);
                ob8Var.y3 = a8Var;
                a8Var.j(qf6.M0(2131744446, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = ob8Var.y3;
                a8Var2.Q = new cb8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new db8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(ob8Var.y3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(wtb.H8, x73Var, ob8Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, sye.o(-1, 8));
            }
            byte b4 = 13;
            if (ob8Var.w1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = ob8Var.w2;
                qfb qfbVar = isEmpty ? new qfb(3, i6, new ArrayList()) : new qfb(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                x73Var2 = x73Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, qf6.M0(2131742420, null), false, x73Var2);
                c.setSubtext(qfbVar.toString());
                c.setOnClickListener(new vz4(this, qfbVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                x73Var2 = x73Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (ob8Var.w1 || this.f) {
                j8 j8Var2 = new j8(wtb.H8, x73Var2, ob8Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, sye.o(-1, 8));
            }
            if (!ob8Var.W2 && !nb8Var.f && ((ob8Var.C0() || ah7.s1(ob8Var.w2).l5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, qf6.M0(ob8Var.C0() ? 2131751245 : 2131751177, null), false, x73Var2);
                ob8Var.m1 = c2;
                x73 x73Var13 = x73Var2;
                x73Var2 = x73Var13;
                c2.setOnClickListener(new vh(this, x73Var13, this.r, hibVar, this.s, (byte) 12));
                if (ob8Var.M1.L(ob8Var.v1) && nb8Var.e && !mka.b()) {
                    ob8Var.m1.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = nb8Var.a;
            if (storyItem5 == null || !nb8Var.e || nb8Var.f || !(storyItem5.pinned || ob8Var.D0())) {
                x73Var3 = x73Var2;
            } else {
                x73Var3 = x73Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, qf6.M0(2131744312, null), false, x73Var2).setOnClickListener(new vh(this, this.r, storyItem, hibVar, this.s, (byte) 13));
            }
            if ((ob8Var.w1 || (ob8Var.x1 && ah7.s1(ob8Var.w2).O1().g(storyItem.dialogId))) && !nb8Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (ob8Var.w1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745622;
                        str = null;
                    }
                    M0 = qf6.M0(i, str);
                } else {
                    M0 = qf6.M0(!z6 ? 2131745623 : 2131746026, null);
                }
                x73 x73Var14 = x73Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, x73Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                e93 e93Var = new e93(this, storyItem, z7, x73Var14, (byte) 4);
                ib8Var = this;
                x73Var4 = x73Var14;
                c3.setOnClickListener(e93Var);
            } else {
                ib8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                x73Var4 = x73Var3;
            }
            ib8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (ob8Var.W2 || nb8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                x73Var5 = x73Var4;
            } else {
                if (nb8Var.e) {
                    i3 = 2131745621;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745652;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                x73Var5 = x73Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, qf6.M0(i3, str3), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 11));
            }
            if (!ah7.s1(ob8Var.w2).N3() && !nb8Var.f && !ob8Var.x1) {
                ob8Var.u0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (ob8Var.x1 && ob8Var.O2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, qf6.M0(2131751719, null), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 12));
            }
            if (ob8Var.O2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, qf6.M0(2131752955, null), false, x73Var5).setOnClickListener(new db8(ib8Var, b4));
            }
            TL_stories.StoryItem storyItem6 = nb8Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (yd6Var2 = yd6.N) != null && yd6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    yd6 yd6Var3 = yd6.N;
                    boolean z8 = yd6Var3 != null && yd6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = qf6.M0(2131743488, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = qf6.M0(2131748057, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, x73Var5).setOnClickListener(new v6((byte) 6, ib8Var, z8));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, qf6.M0(2131754747, str2), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 14));
                }
            }
            if (nb8Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, qf6.M0(2131746936, null), false, x73Var5).setOnClickListener(new View.OnClickListener(ib8Var) { // from class: eb8
                    public final /* synthetic */ ib8 b;

                    {
                        this.b = ib8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        hib hibVar2 = hibVar;
                        ib8 ib8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                ib8 ib8Var3 = ib8Var2.x.n1;
                                if (ib8Var3 != null) {
                                    ib8Var3.a();
                                }
                                hibVar2.S();
                                break;
                            default:
                                ib8 ib8Var4 = ib8Var2.x.n1;
                                if (ib8Var4 != null) {
                                    ib8Var4.a();
                                }
                                hibVar2.S();
                                break;
                        }
                    }
                });
            }
            if (nb8Var.f && (ob8Var.v1 == ygc.h(ob8Var.w2).e() || oe2.w(14, ah7.s1(ob8Var.w2).M0(Long.valueOf(-ob8Var.v1))) || ((yd6Var = hibVar.B0) != null && nb8Var.i(yd6Var.j()) && (groupCall = hibVar.B0.s) != null && groupCall.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, qf6.M0(2131748533, null), false, x73Var5).setOnClickListener(new fb8(ib8Var, x73Var5, hibVar, (byte) 0));
            }
            if (nb8Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, qf6.M0(2131748563, null), false, x73Var5);
                int i7 = wtb.q7;
                c4.h(0.12f, i7);
                c4.d(x73Var5.i(i7), x73Var5.i(i7));
                c4.setOnClickListener(new fb8(ib8Var, x73Var5, hibVar, (byte) 1));
            }
            if (!nb8Var.f) {
                if (!ob8Var.w1) {
                    xbb O1 = ah7.s1(ob8Var.w2).O1();
                    TL_stories.StoryItem storyItem7 = nb8Var.a;
                    int i8 = O1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != ygc.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                TLRPC.User X1 = ah7.s1(i8).X1(Long.valueOf(storyItem7.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                TLRPC.Chat M04 = ah7.s1(i8).M0(Long.valueOf(-storyItem7.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z9 = storyItem7.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = M04.admin_rights;
                                            if (tL_chatAdminRights2 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList = null;
                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, qf6.M0(2131751555, null), false, x73Var5);
                int i9 = wtb.q7;
                c5.h(0.12f, i9);
                c5.d(x73Var5.i(i9), x73Var5.i(i9));
                b = 1;
                c5.setOnClickListener(new db8(ib8Var, b));
                r22 = (nb8Var != null || (storyItem3 = nb8Var.a) == null || (messageMedia = storyItem3.media) == null || (!u87.W2(messageMedia.document) && ((photo = nb8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (nb8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = nb8Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < nb8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = nb8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = em.e(ob8Var.w2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (j12 = u87.j1(e)) != null && !hashSet2.contains(Long.valueOf(j12.id))) {
                                        hashSet2.add(Long.valueOf(j12.id));
                                        arrayList4.add(j12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = nb8Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        wbb wbbVar = nb8Var.b;
                        if (wbbVar != null && (wdbVar = wbbVar.c) != null) {
                            if (wdbVar.T0 != null) {
                                for (int i11 = 0; i11 < nb8Var.b.c.T0.size(); i11++) {
                                    nkc nkcVar = (nkc) nb8Var.b.c.T0.get(i11);
                                    if (nkcVar.a == 4 && (mediaArea = nkcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = em.e(ob8Var.w2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (j1 = u87.j1(e2)) != null && !hashSet2.contains(Long.valueOf(j1.id))) {
                                                hashSet2.add(Long.valueOf(j1.id));
                                                arrayList4.add(j1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = nb8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (pmVarArr = (pm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pm.class)) != null) {
                                int i12 = 0;
                                while (i12 < pmVarArr.length) {
                                    pm pmVar = pmVarArr[i12];
                                    TLRPC.Document document = pmVar.document;
                                    if (document == null) {
                                        x73Var7 = x73Var5;
                                        document = em.e(ob8Var.w2, pmVar.documentId);
                                    } else {
                                        x73Var7 = x73Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet j13 = u87.j1(document);
                                        context2 = context3;
                                        if (!hashSet2.contains(Long.valueOf(j13.id))) {
                                            hashSet2.add(Long.valueOf(j13.id));
                                            arrayList4.add(j13);
                                        }
                                    }
                                    i12++;
                                    context3 = context2;
                                    x73Var5 = x73Var7;
                                }
                            }
                        }
                    } else {
                        for (int i13 = 0; i13 < nb8Var.a.entities.size(); i13++) {
                            TLRPC.MessageEntity messageEntity = nb8Var.a.entities.get(i13);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = em.e(ob8Var.w2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet j14 = u87.j1(document2);
                                    if (!hashSet2.contains(Long.valueOf(j14.id))) {
                                        hashSet2.add(Long.valueOf(j14.id));
                                        arrayList4.add(j14);
                                    }
                                }
                            }
                        }
                    }
                    x73Var6 = x73Var5;
                    context = context3;
                    arrayList2 = arrayList4;
                } else {
                    x73Var6 = x73Var5;
                    context = context3;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    x73 x73Var15 = x73Var6;
                    j8 j8Var3 = new j8(wtb.H8, x73Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, sye.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = nb8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    odb odbVar = new odb(ib8Var.r, ob8Var.w2, tLObject, nb8Var.a, r22, arrayList2, x73Var15);
                    odbVar.setOnClickListener(new sz5(ib8Var, odbVar, (byte) 19));
                    odbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(odbVar, sye.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = fu7.p(ob8Var.v1, 0L, false);
            boolean d0 = NotificationsCustomSettingsActivity.d0(ob8Var.w2, ob8Var.v1);
            long j2 = ob8Var.v1;
            int i14 = ob8Var.w2;
            if (j2 > 0) {
                ?? X12 = ah7.s1(i14).X1(Long.valueOf(ob8Var.v1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = ah7.s1(i14).M0(Long.valueOf(-ob8Var.v1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : mhc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (mhc.C(ob8Var.v1) || ob8Var.C0()) {
                b2 = 5;
                x73Var8 = x73Var11;
                ib8Var = this;
            } else {
                if (d0) {
                    chat2 = M03;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, qf6.M0(2131747577, null), false, x73Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: gb8
                        public final /* synthetic */ ib8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            x73 x73Var16 = x73Var11;
                            String str7 = p;
                            ib8 ib8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    ob8 ob8Var2 = ib8Var2.x;
                                    ah7.s1(ob8Var2.w2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    fu7.n(ob8Var2.w2).c0(ob8Var2.v1, 0L, true);
                                    u31 V = new c41(ob8Var2.W0, x73Var16).V(Arrays.asList(tLObject2), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ib8 ib8Var3 = ob8Var2.n1;
                                    if (ib8Var3 != null) {
                                        ib8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ob8 ob8Var3 = ib8Var2.x;
                                    ah7.s1(ob8Var3.w2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    fu7.n(ob8Var3.w2).c0(ob8Var3.v1, 0L, true);
                                    u31 V2 = new c41(ob8Var3.W0, x73Var16).V(Arrays.asList(tLObject2), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ib8 ib8Var4 = ob8Var3.n1;
                                    if (ib8Var4 != null) {
                                        ib8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    x73Var8 = x73Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = M03;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, qf6.M0(2131747574, null), false, x73Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: gb8
                        public final /* synthetic */ ib8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            x73 x73Var16 = x73Var11;
                            String str7 = p;
                            ib8 ib8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    ob8 ob8Var2 = ib8Var2.x;
                                    ah7.s1(ob8Var2.w2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    fu7.n(ob8Var2.w2).c0(ob8Var2.v1, 0L, true);
                                    u31 V = new c41(ob8Var2.W0, x73Var16).V(Arrays.asList(tLObject2), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ib8 ib8Var3 = ob8Var2.n1;
                                    if (ib8Var3 != null) {
                                        ib8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ob8 ob8Var3 = ib8Var2.x;
                                    ah7.s1(ob8Var3.w2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    fu7.n(ob8Var3.w2).c0(ob8Var3.v1, 0L, true);
                                    u31 V2 = new c41(ob8Var3.W0, x73Var16).V(Arrays.asList(tLObject2), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ib8 ib8Var4 = ob8Var3.n1;
                                    if (ib8Var4 != null) {
                                        ib8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    x73Var8 = x73Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                iw6.d0(ob8Var.w2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !iw6.d0(ob8Var.w2).I(ob8Var.v1)) ? z : true;
                if (ob8Var.v1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || oe2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    ib8Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, qf6.M0(2131744389, null), false, x73Var8).setOnClickListener(new db8(ib8Var, (byte) 3));
                } else {
                    ib8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, qf6.M0(2131743553, null), false, x73Var8).setOnClickListener(new db8(ib8Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, qf6.M0(2131754138, null), false, x73Var8).setOnClickListener(new db8(ib8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (nb8Var2.f) {
                x73Var9 = x73Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, qf6.M0(2131746936, null), false, x73Var8).setOnClickListener(new View.OnClickListener(ib8Var) { // from class: eb8
                    public final /* synthetic */ ib8 b;

                    {
                        this.b = ib8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        hib hibVar2 = hibVar;
                        ib8 ib8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                ib8 ib8Var3 = ib8Var2.x.n1;
                                if (ib8Var3 != null) {
                                    ib8Var3.a();
                                }
                                hibVar2.S();
                                break;
                            default:
                                ib8 ib8Var4 = ib8Var2.x.n1;
                                if (ib8Var4 != null) {
                                    ib8Var4.a();
                                }
                                hibVar2.S();
                                break;
                        }
                    }
                });
            } else {
                x73Var9 = x73Var8;
            }
            if (ah7.s1(ob8Var.w2).N3() || !nb8Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = ah7.s1(ob8Var.w2).T3;
                int i15 = 2131744147;
                if (ygc.h(ob8Var.w2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i15 = 2131744150;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = qf6.M0(i15, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, x73Var10).setOnClickListener(new v6(b2, ob8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = ob8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    ca8 ca8Var = new ca8(ob8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = pl.M(24.0f);
                    int M2 = pl.M(24.0f);
                    ca8Var.e = M;
                    ca8Var.f = M2;
                    int M3 = pl.M(1.0f);
                    int i16 = -pl.M(2.0f);
                    ca8Var.s = M3;
                    ca8Var.w = i16;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, qf6.M0(2131744147, null), false, x73Var10);
                    c8.setOnClickListener(new v98(ob8Var, (byte) 11));
                    c8.setIcon(ca8Var);
                }
            }
            if (ob8Var.W2 || !ob8Var.M2 || nb8Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                x73Var5 = x73Var9;
            } else {
                if (ygc.h(ob8Var.w2).p()) {
                    x73Var5 = x73Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, qf6.M0(2131745642, null), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 6));
                } else {
                    x73Var5 = x73Var9;
                    if (!ah7.s1(ob8Var.w2).N3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        ca8 ca8Var2 = new ca8(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, qf6.M0(2131745642, null), false, x73Var5);
                        c9.setIcon(ca8Var2);
                        c9.setOnClickListener(new vz4(ib8Var, c9, hibVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!ah7.s1(ob8Var.w2).N3() && !ob8Var.x1) {
                ob8Var.u0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (ob8Var.O2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, qf6.M0(2131751719, null), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 7));
            }
            if (ob8Var.O2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, qf6.M0(2131752955, null), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = nb8Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, p9c.B0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, qf6.M0(2131749050, null), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 9));
                } else {
                    zac zacVar = ah7.s1(ob8Var.w2).l4;
                    TL_stories.StoryItem storyItem11 = nb8Var2.a;
                    zacVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !tx3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, p9c.B0())) || ((str4 = storyItem11.detectedLng) != null && !zacVar.v(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, qf6.M0(2131743595, null), false, x73Var5).setOnClickListener(new db8(ib8Var, (byte) 10));
                        ib8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, nb8Var2.a);
                        if (!ob8Var.W2 && !mhc.C(ob8Var.v1) && !ob8Var.C0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, qf6.M0(2131745942, null), false, x73Var5).setOnClickListener(new fb8(ib8Var, hibVar, x73Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        nb8Var = nb8Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            ib8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, nb8Var2.a);
            if (!ob8Var.W2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, qf6.M0(2131745942, null), false, x73Var5).setOnClickListener(new fb8(ib8Var, hibVar, x73Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            nb8Var = nb8Var2;
        }
        b = 1;
        arrayList = null;
        if (nb8Var != null) {
        }
        if (nb8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        x73 x73Var152 = x73Var6;
        j8 j8Var32 = new j8(wtb.H8, x73Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, sye.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = nb8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        odb odbVar2 = new odb(ib8Var.r, ob8Var.w2, tLObject, nb8Var.a, r22, arrayList2, x73Var152);
        odbVar2.setOnClickListener(new sz5(ib8Var, odbVar2, (byte) 19));
        odbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(odbVar2, sye.o(-1, -2));
    }

    @Override // f9
    public final void k() {
        if (!this.c && !this.w[0]) {
            pl.e3(new ya8(this, (byte) 3));
        }
        ob8 ob8Var = this.x;
        ob8Var.n1 = null;
        ob8Var.m1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        nb8 nb8Var;
        boolean z2 = this.f;
        ob8 ob8Var = this.x;
        if (!z2 || ((nb8Var = ob8Var.I1) != null && nb8Var.b != null)) {
            ob8Var.w3 = null;
            ob8Var.x3 = null;
            return;
        }
        Context context = ob8Var.getContext();
        mo8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final up4 up4Var = new up4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
        p17 p17Var = new p17((byte) 22);
        a8[] a8VarArr = new a8[5];
        p17Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        p17Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, qf6.M0(2131753741, null), false, null);
        c.setOnClickListener(new v70(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(pl.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (qf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pl.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        p17Var.c = v7Var;
        v7Var.setMinimumWidth(pl.M(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new ca2(up4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, sye.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(pl.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (qf6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = pl.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, qf6.M0(2131744904, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: vi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                up4 up4Var2 = up4Var;
                switch (b3) {
                    case 0:
                        up4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        up4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        up4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        up4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        up4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, qf6.M0(2131744907, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: vi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                up4 up4Var2 = up4Var;
                switch (b32) {
                    case 0:
                        up4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        up4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        up4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        up4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        up4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, qf6.M0(2131744908, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: vi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                up4 up4Var2 = up4Var;
                switch (b32) {
                    case 0:
                        up4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        up4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        up4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        up4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        up4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, qf6.M0(2131744911, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: vi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                up4 up4Var2 = up4Var;
                switch (b32) {
                    case 0:
                        up4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        up4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        up4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        up4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        up4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, qf6.M0(2131744905, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: vi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                up4 up4Var2 = up4Var;
                switch (b32) {
                    case 0:
                        up4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        up4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        up4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        up4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        up4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        ob8Var.w3 = p17Var;
        p17Var.E0(true, hib.B1);
        Context context2 = ob8Var.getContext();
        x73 x73Var = this.d;
        a8 a8Var = new a8(0, x73Var, context2, false, false);
        ob8Var.x3 = a8Var;
        a8Var.j(qf6.M0(2131744912, null), R.drawable.msg_speed, null);
        ob8Var.i1(true);
        ob8Var.x3.setMinimumWidth(pl.M(196.0f));
        ob8Var.x3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ob8Var.x3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ob8Var.x3.getLayoutParams();
        if (qf6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = pl.M(48.0f);
        ob8Var.x3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) ob8Var.w3.b);
        a8 a8Var2 = ob8Var.x3;
        a8Var2.Q = new cb8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new db8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(wtb.H8, x73Var, ob8Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        ob8 ob8Var = this.x;
        if (!ob8Var.x1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = ah7.s1(ob8Var.w2).M0(Long.valueOf(-ob8Var.v1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = ah7.s1(ob8Var.w2).N0(M0.id);
        if (N0 == null) {
            N0 = pj7.a0(ob8Var.w2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, qf6.M0(2131743178, null), false, this.d).setOnClickListener(new kg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 13));
    }
}
