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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class sb8 extends i9 {
    public boolean c;
    public final /* synthetic */ j63 d;
    public final /* synthetic */ efb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ vb8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ xb8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb8(xb8 xb8Var, Context context, j63 j63Var, j63 j63Var2, efb efbVar, boolean z, boolean z2, boolean z3, Context context2, vb8 vb8Var, boolean[] zArr) {
        super(context, j63Var, true);
        this.x = xb8Var;
        this.d = j63Var2;
        this.e = efbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = vb8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:262:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x08fa, code lost:
    
        if (r2.bot_can_edit != false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0925, code lost:
    
        if (r2.delete_stories != false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x092f, code lost:
    
        if (r0.delete_stories != false) goto L340;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0b2e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0af7  */
    /* JADX WARN: Type inference failed for: r1v139, types: [s8d] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v4 */
    @Override // i9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        e0d e0dVar;
        j63 j63Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        e0d e0dVar2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        j63 j63Var2;
        j63 j63Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final sb8 sb8Var;
        j63 j63Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        j63 j63Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        id6 id6Var;
        tyb tybVar;
        id6 id6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        j63 j63Var6;
        ArrayList arrayList2;
        TLObject tLObject;
        bbb bbbVar;
        pn[] pnVarArr;
        r9c r9cVar;
        q6c o1;
        ArrayList<fec> arrayList3;
        j63 j63Var7;
        q6c o12;
        e0d e0dVar3;
        mfc mfcVar;
        TLRPC.Photo photo;
        iqb O0;
        iqb iqbVar;
        s8d s8dVar;
        byte b2;
        j63 j63Var8;
        j63 j63Var9;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str4;
        int i5;
        iqb iqbVar2;
        long j;
        boolean z;
        s8d s8dVar2;
        boolean z2;
        boolean z3;
        xb8 xb8Var = this.x;
        j63 j63Var10 = xb8Var.f0;
        wb8 wb8Var = xb8Var.s1;
        boolean z4 = this.h;
        Context context = this.r;
        final efb efbVar = this.e;
        final j63 j63Var11 = this.d;
        if (z4 || wb8Var.b != null) {
            e0d e0dVar4 = wb8Var.a;
            if (wb8Var.b != null) {
                e0dVar = e0dVar4;
                j63Var = j63Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, rf6.M0(2131752532, null), false, j63Var11).setOnClickListener(new nb8(this, (byte) 0));
            } else {
                e0dVar = e0dVar4;
                j63Var = j63Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (e0dVar == null) {
                return;
            }
            if ((xb8Var.g1 || xb8Var.w1.g(xb8Var.f1)) && !wb8Var.f && (e0dVar2 = wb8Var.a) != null) {
                HashSet hashSet = e0dVar2.albums != null ? new HashSet(e0dVar2.albums) : new HashSet();
                wx5 wx5Var = new wx5(actionBarPopupWindow$ActionBarPopupWindowLayout2, j63Var);
                wx5Var.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new ow2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                wx5Var.k();
                h8b A = xb8Var.getStoriesController().A(xb8Var.f1, true);
                h8b A2 = xb8Var.w1.A(xb8Var.f1, false);
                boolean z5 = A2 != null && A2.a();
                j63 j63Var12 = j63Var;
                j63Var = j63Var12;
                wx5.e(wx5Var, A, hashSet, z5, new ky7((Object) this, (Object) j63Var, (Object) e0dVar2, (byte) 14), new qv0((Object) this, (Object) hashSet, (Object) e0dVar2, (Object) j63Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(wx5Var.I);
                c8 c8Var = new c8(0, j63Var, xb8Var.getContext(), false, false);
                xb8Var.i3 = c8Var;
                c8Var.k(rf6.M0(2131744223, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = xb8Var.i3;
                c8Var2.T = new mb8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                c8Var2.setOnClickListener(new nb8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(xb8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(ave.B8, j63Var, xb8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, g2i.o(-1, 8));
            }
            byte b4 = 13;
            if (xb8Var.g1) {
                boolean isEmpty = e0dVar.privacy.isEmpty();
                int i6 = xb8Var.g2;
                rcb rcbVar = isEmpty ? new rcb(3, i6, new ArrayList()) : new rcb(i6, e0dVar.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                j63Var2 = j63Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, rf6.M0(2131742187, null), false, j63Var2);
                c.setSubtext(rcbVar.toString());
                c.setOnClickListener(new v05(this, rcbVar, e0dVar, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                j63Var2 = j63Var;
            }
            t(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (xb8Var.g1 || this.f) {
                l8 l8Var2 = new l8(ave.B8, j63Var2, xb8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, g2i.o(-1, 8));
            }
            if (!xb8Var.G2 && !wb8Var.f && ((xb8Var.u0() || gg7.w1(xb8Var.g2).p5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, rf6.M0(xb8Var.u0() ? 2131751211 : 2131751143, null), false, j63Var2);
                xb8Var.W0 = c2;
                j63 j63Var13 = j63Var2;
                j63Var2 = j63Var13;
                c2.setOnClickListener(new bj(this, j63Var13, this.r, efbVar, this.s, (byte) 12));
                if (xb8Var.w1.L(xb8Var.f1) && wb8Var.e && !oia.b()) {
                    xb8Var.W0.setAlpha(0.5f);
                }
            }
            e0d e0dVar5 = wb8Var.a;
            if (e0dVar5 == null || !wb8Var.e || wb8Var.f || !(e0dVar5.pinned || xb8Var.v0())) {
                j63Var3 = j63Var2;
            } else {
                j63Var3 = j63Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, rf6.M0(2131744088, null), false, j63Var2).setOnClickListener(new bj(this, this.r, e0dVar, efbVar, this.s, (byte) 13));
            }
            if ((xb8Var.g1 || (xb8Var.h1 && gg7.w1(xb8Var.g2).S1().g(e0dVar.dialogId))) && !wb8Var.f) {
                boolean z6 = e0dVar.pinned;
                boolean z7 = !z6;
                if (xb8Var.g1) {
                    if (z6) {
                        str = null;
                        i = 2131754090;
                    } else {
                        i = 2131745438;
                        str = null;
                    }
                    M0 = rf6.M0(i, str);
                } else {
                    M0 = rf6.M0(!z6 ? 2131745439 : 2131745843, null);
                }
                j63 j63Var14 = j63Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, j63Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                q73 q73Var = new q73(this, e0dVar, z7, j63Var14, (byte) 5);
                sb8Var = this;
                j63Var4 = j63Var14;
                c3.setOnClickListener(q73Var);
            } else {
                sb8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                j63Var4 = j63Var3;
            }
            sb8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout4, e0dVar);
            if (xb8Var.G2 || wb8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                j63Var5 = j63Var4;
            } else {
                if (wb8Var.e) {
                    i3 = 2131745437;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745468;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                j63Var5 = j63Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, rf6.M0(i3, str3), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 11));
            }
            if (!gg7.w1(xb8Var.g2).R3() && !wb8Var.f && !xb8Var.h1) {
                xb8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (xb8Var.h1 && xb8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, rf6.M0(2131751685, null), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 12));
            }
            if (xb8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, rf6.M0(2131752925, null), false, j63Var5).setOnClickListener(new nb8(sb8Var, b4));
            }
            e0d e0dVar6 = wb8Var.a;
            if (e0dVar6 != null) {
                mfc mfcVar2 = e0dVar6.media;
                if ((mfcVar2 instanceof ngc) && (id6Var2 = id6.Q) != null && id6Var2.i(((ngc) mfcVar2).call)) {
                    id6 id6Var3 = id6.Q;
                    boolean z8 = id6Var3 != null && id6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = rf6.M0(2131743262, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = rf6.M0(2131747915, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, j63Var5).setOnClickListener(new y6(sb8Var, z8, (byte) 6));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, rf6.M0(2131754747, str2), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 14));
                }
            }
            if (wb8Var.f) {
                final byte b5 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, rf6.M0(2131746753, null), false, j63Var5).setOnClickListener(new View.OnClickListener(sb8Var) { // from class: ob8
                    public final /* synthetic */ sb8 b;

                    {
                        this.b = sb8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        efb efbVar2 = efbVar;
                        sb8 sb8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                sb8 sb8Var3 = sb8Var2.x.X0;
                                if (sb8Var3 != null) {
                                    sb8Var3.a();
                                }
                                efbVar2.S();
                                break;
                            default:
                                sb8 sb8Var4 = sb8Var2.x.X0;
                                if (sb8Var4 != null) {
                                    sb8Var4.a();
                                }
                                efbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (wb8Var.f && (xb8Var.f1 == zhf.h(xb8Var.g2).e() || gd2.w(14, gg7.w1(xb8Var.g2).O0(Long.valueOf(-xb8Var.f1))) || ((id6Var = efbVar.E0) != null && wb8Var.i(id6Var.j()) && (tybVar = efbVar.E0.s) != null && tybVar.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, rf6.M0(2131748426, null), false, j63Var5).setOnClickListener(new pb8(sb8Var, j63Var5, efbVar, (byte) 0));
            }
            if (wb8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, rf6.M0(2131748456, null), false, j63Var5);
                int i7 = ave.k7;
                c4.i(0.12f, i7);
                c4.d(j63Var5.h(i7), j63Var5.h(i7));
                c4.setOnClickListener(new pb8(sb8Var, j63Var5, efbVar, (byte) 1));
            }
            if (!wb8Var.f) {
                if (!xb8Var.g1) {
                    t8b S1 = gg7.w1(xb8Var.g2).S1();
                    e0d e0dVar7 = wb8Var.a;
                    int i8 = S1.a;
                    if (e0dVar7 != null) {
                        if (e0dVar7.dialogId != zhf.h(i8).e()) {
                            if (e0dVar7.dialogId > 0) {
                                s8d b22 = gg7.w1(i8).b2(Long.valueOf(e0dVar7.dialogId));
                                if (b22 != null) {
                                    if (b22.bot) {
                                    }
                                }
                            }
                            if (e0dVar7.dialogId < 0) {
                                iqb O02 = gg7.w1(i8).O0(Long.valueOf(-e0dVar7.dialogId));
                                if (O02 != null) {
                                    if (!O02.creator) {
                                        boolean z9 = e0dVar7.out;
                                        if (z9) {
                                            jqb jqbVar = O02.admin_rights;
                                            if (jqbVar != null) {
                                                if (!jqbVar.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            jqb jqbVar2 = O02.admin_rights;
                                            if (jqbVar2 != null) {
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
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, rf6.M0(2131751521, null), false, j63Var5);
                int i9 = ave.k7;
                c5.i(0.12f, i9);
                c5.d(j63Var5.h(i9), j63Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new nb8(sb8Var, b));
                r22 = (wb8Var != null || (e0dVar3 = wb8Var.a) == null || (mfcVar = e0dVar3.media) == null || (!z77.j3(mfcVar.document) && ((photo = wb8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (wb8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    e0d e0dVar8 = wb8Var.a;
                    if (e0dVar8 != null && e0dVar8.media_areas != null) {
                        for (int i10 = 0; i10 < wb8Var.a.media_areas.size(); i10++) {
                            r9c r9cVar2 = wb8Var.a.media_areas.get(i10);
                            if (r9cVar2 instanceof bac) {
                                qqc qqcVar = r9cVar2.reaction;
                                if (qqcVar instanceof uqc) {
                                    TLRPC.Document e = en.e(xb8Var.g2, ((uqc) qqcVar).document_id);
                                    if (e != null && (o12 = z77.o1(e)) != null && !hashSet2.contains(Long.valueOf(o12.id))) {
                                        hashSet2.add(Long.valueOf(o12.id));
                                        arrayList2.add(o12);
                                    }
                                }
                            }
                        }
                    }
                    e0d e0dVar9 = wb8Var.a;
                    if (e0dVar9 == null || (arrayList3 = e0dVar9.entities) == null || arrayList3.isEmpty()) {
                        j63Var6 = j63Var5;
                        s8b s8bVar = wb8Var.b;
                        if (s8bVar != null && (bbbVar = s8bVar.c) != null) {
                            if (bbbVar.T0 != null) {
                                for (int i11 = 0; i11 < wb8Var.b.c.T0.size(); i11++) {
                                    zlf zlfVar = (zlf) wb8Var.b.c.T0.get(i11);
                                    if (zlfVar.a == 4 && (r9cVar = zlfVar.N) != null) {
                                        qqc qqcVar2 = r9cVar.reaction;
                                        if (qqcVar2 instanceof uqc) {
                                            TLRPC.Document e2 = en.e(xb8Var.g2, ((uqc) qqcVar2).document_id);
                                            if (e2 != null && (o1 = z77.o1(e2)) != null && !hashSet2.contains(Long.valueOf(o1.id))) {
                                                hashSet2.add(Long.valueOf(o1.id));
                                                arrayList2.add(o1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = wb8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pn.class)) != null) {
                                for (pn pnVar : pnVarArr) {
                                    TLRPC.Document document = pnVar.document;
                                    if (document == null) {
                                        document = en.e(xb8Var.g2, pnVar.documentId);
                                    }
                                    if (document != null) {
                                        q6c o13 = z77.o1(document);
                                        if (!hashSet2.contains(Long.valueOf(o13.id))) {
                                            hashSet2.add(Long.valueOf(o13.id));
                                            arrayList2.add(o13);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int i12 = 0;
                        while (i12 < wb8Var.a.entities.size()) {
                            fec fecVar = wb8Var.a.entities.get(i12);
                            if (fecVar instanceof nec) {
                                nec necVar = (nec) fecVar;
                                TLRPC.Document document2 = necVar.document;
                                if (document2 == null) {
                                    j63Var7 = j63Var5;
                                    document2 = en.e(xb8Var.g2, necVar.document_id);
                                } else {
                                    j63Var7 = j63Var5;
                                }
                                if (document2 != null) {
                                    q6c o14 = z77.o1(document2);
                                    if (!hashSet2.contains(Long.valueOf(o14.id))) {
                                        hashSet2.add(Long.valueOf(o14.id));
                                        arrayList2.add(o14);
                                    }
                                }
                            } else {
                                j63Var7 = j63Var5;
                            }
                            i12++;
                            j63Var5 = j63Var7;
                        }
                        j63Var6 = j63Var5;
                    }
                } else {
                    j63Var6 = j63Var5;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    j63 j63Var15 = j63Var6;
                    l8 l8Var3 = new l8(ave.B8, j63Var15, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, g2i.o(-1, 8));
                    mfc mfcVar3 = wb8Var.a.media;
                    tLObject = mfcVar3.document;
                    if (tLObject == null) {
                        tLObject = mfcVar3.photo;
                    }
                    tab tabVar = new tab(sb8Var.r, xb8Var.g2, tLObject, wb8Var.a, r22, arrayList2, j63Var15);
                    tabVar.setOnClickListener(new kx5(sb8Var, tabVar, (byte) 21));
                    tabVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(tabVar, g2i.o(-1, -2));
                }
                return;
            }
        } else {
            t(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String r = vu7.r(xb8Var.f1, 0L, false);
            boolean k0 = NotificationsCustomSettingsActivity.k0(xb8Var.g2, xb8Var.f1);
            long j2 = xb8Var.f1;
            int i13 = xb8Var.g2;
            if (j2 > 0) {
                ?? b23 = gg7.w1(i13).b2(Long.valueOf(xb8Var.f1));
                iqbVar = b23;
                O0 = null;
                s8dVar = b23;
            } else {
                O0 = gg7.w1(i13).O0(Long.valueOf(-xb8Var.f1));
                iqbVar = O0;
                s8dVar = null;
            }
            String trim = s8dVar == null ? O0 == null ? "" : O0.title : iif.k(s8dVar, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (iif.C(xb8Var.f1) || xb8Var.u0()) {
                b2 = 5;
                j63Var8 = j63Var11;
                sb8Var = this;
            } else {
                if (k0) {
                    iqbVar2 = O0;
                    j = 0;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, rf6.M0(2131747395, null), false, j63Var11);
                    final byte b6 = 0;
                    s8dVar2 = s8dVar;
                    z = false;
                    final iqb iqbVar3 = iqbVar;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: qb8
                        public final /* synthetic */ sb8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = iqbVar3;
                            j63 j63Var16 = j63Var11;
                            String str7 = r;
                            sb8 sb8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    xb8 xb8Var2 = sb8Var2.x;
                                    gg7.w1(xb8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    vu7.o(xb8Var2.g2).g0(xb8Var2.f1, 0L, true);
                                    c41 V = new j41(xb8Var2.G0, j63Var16).V(Arrays.asList(tLObject2), pm.X2(rf6.a0("NotificationsStoryMutedHint", null, 2131747394, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    sb8 sb8Var3 = xb8Var2.X0;
                                    if (sb8Var3 != null) {
                                        sb8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    xb8 xb8Var3 = sb8Var2.x;
                                    gg7.w1(xb8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    vu7.o(xb8Var3.g2).g0(xb8Var3.f1, 0L, true);
                                    c41 V2 = new j41(xb8Var3.G0, j63Var16).V(Arrays.asList(tLObject2), pm.X2(rf6.a0("NotificationsStoryUnmutedHint", null, 2131747391, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    sb8 sb8Var4 = xb8Var3.X0;
                                    if (sb8Var4 != null) {
                                        sb8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    j63Var8 = j63Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    iqbVar2 = O0;
                    j = 0;
                    final iqb iqbVar4 = iqbVar;
                    z = false;
                    s8dVar2 = s8dVar;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, rf6.M0(2131747392, null), false, j63Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: qb8
                        public final /* synthetic */ sb8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = iqbVar4;
                            j63 j63Var16 = j63Var11;
                            String str7 = r;
                            sb8 sb8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    xb8 xb8Var2 = sb8Var2.x;
                                    gg7.w1(xb8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    vu7.o(xb8Var2.g2).g0(xb8Var2.f1, 0L, true);
                                    c41 V = new j41(xb8Var2.G0, j63Var16).V(Arrays.asList(tLObject2), pm.X2(rf6.a0("NotificationsStoryMutedHint", null, 2131747394, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    sb8 sb8Var3 = xb8Var2.X0;
                                    if (sb8Var3 != null) {
                                        sb8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    xb8 xb8Var3 = sb8Var2.x;
                                    gg7.w1(xb8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    vu7.o(xb8Var3.g2).g0(xb8Var3.f1, 0L, true);
                                    c41 V2 = new j41(xb8Var3.G0, j63Var16).V(Arrays.asList(tLObject2), pm.X2(rf6.a0("NotificationsStoryUnmutedHint", null, 2131747391, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    sb8 sb8Var4 = xb8Var3.X0;
                                    if (sb8Var4 != null) {
                                        sb8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    j63Var8 = j63Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                cw6.e0(xb8Var.g2).Q0(true);
                boolean z11 = (s8dVar2 == null || s8dVar2.contact || !cw6.e0(xb8Var.g2).J(xb8Var.f1)) ? z : true;
                if (xb8Var.f1 > j) {
                    z2 = (s8dVar2 == null || !s8dVar2.contact) ? z : true;
                    if (s8dVar2 != null) {
                    }
                    z3 = z;
                } else {
                    iqb iqbVar5 = iqbVar2;
                    z2 = (iqbVar5 == null || gd2.r0(iqbVar5)) ? z : true;
                    if (iqbVar5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    sb8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, rf6.M0(2131744166, null), false, j63Var8).setOnClickListener(new nb8(sb8Var, (byte) 3));
                } else {
                    sb8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, rf6.M0(2131743327, null), false, j63Var8).setOnClickListener(new nb8(sb8Var, b2));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, rf6.M0(2131754106, null), false, j63Var8).setOnClickListener(new nb8(sb8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (wb8Var.f) {
                j63Var9 = j63Var8;
                final byte b8 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, rf6.M0(2131746753, null), false, j63Var8).setOnClickListener(new View.OnClickListener(sb8Var) { // from class: ob8
                    public final /* synthetic */ sb8 b;

                    {
                        this.b = sb8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        efb efbVar2 = efbVar;
                        sb8 sb8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                sb8 sb8Var3 = sb8Var2.x.X0;
                                if (sb8Var3 != null) {
                                    sb8Var3.a();
                                }
                                efbVar2.S();
                                break;
                            default:
                                sb8 sb8Var4 = sb8Var2.x.X0;
                                if (sb8Var4 != null) {
                                    sb8Var4.a();
                                }
                                efbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                j63Var9 = j63Var8;
            }
            if (gg7.w1(xb8Var.g2).R3() || !wb8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = gg7.w1(xb8Var.g2).W3;
                int i14 = 2131743923;
                if (zhf.h(xb8Var.g2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i14 = 2131743926;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = rf6.M0(i14, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, j63Var10).setOnClickListener(new y6(xb8Var, z12, b2));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = xb8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    sa8 sa8Var = new sa8(xb8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = pm.M(24.0f);
                    int M2 = pm.M(24.0f);
                    sa8Var.e = M;
                    sa8Var.f = M2;
                    int M3 = pm.M(1.0f);
                    int i15 = -pm.M(2.0f);
                    sa8Var.s = M3;
                    sa8Var.w = i15;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, rf6.M0(2131743923, null), false, j63Var10);
                    c8.setOnClickListener(new la8(xb8Var, (byte) 11));
                    c8.setIcon(sa8Var);
                }
            }
            if (xb8Var.G2 || !xb8Var.w2 || wb8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                j63Var5 = j63Var9;
            } else {
                if (zhf.h(xb8Var.g2).p()) {
                    j63Var5 = j63Var9;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, rf6.M0(2131745458, null), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 6));
                } else {
                    j63Var5 = j63Var9;
                    if (!gg7.w1(xb8Var.g2).R3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        sa8 sa8Var2 = new sa8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, rf6.M0(2131745458, null), false, j63Var5);
                        c9.setIcon(sa8Var2);
                        c9.setOnClickListener(new v05(sb8Var, c9, efbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!gg7.w1(xb8Var.g2).R3() && !xb8Var.h1) {
                xb8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (xb8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, rf6.M0(2131751685, null), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 7));
            }
            if (xb8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, rf6.M0(2131752925, null), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 8));
            }
            e0d e0dVar10 = wb8Var.a;
            if (e0dVar10 != null) {
                if (e0dVar10.translated && TextUtils.equals(e0dVar10.translatedLng, paf.D0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, rf6.M0(2131748946, null), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 9));
                } else {
                    ecf ecfVar = gg7.w1(xb8Var.g2).o4;
                    e0d e0dVar11 = wb8Var.a;
                    ecfVar.getClass();
                    if (e0dVar11 != null && !TextUtils.isEmpty(e0dVar11.caption) && !wx3.d(e0dVar11.caption) && ((e0dVar11.detectedLng == null && e0dVar11.translatedText != null && TextUtils.equals(e0dVar11.translatedLng, paf.D0())) || ((str4 = e0dVar11.detectedLng) != null && !ecfVar.A(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, rf6.M0(2131743369, null), false, j63Var5).setOnClickListener(new nb8(sb8Var, (byte) 10));
                        sb8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout8, wb8Var.a);
                        if (!xb8Var.G2 && !iif.C(xb8Var.f1) && !xb8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, rf6.M0(2131745759, null), false, j63Var5).setOnClickListener(new pb8(sb8Var, efbVar, j63Var5));
                        }
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            sb8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout8, wb8Var.a);
            if (!xb8Var.G2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, rf6.M0(2131745759, null), false, j63Var5).setOnClickListener(new pb8(sb8Var, efbVar, j63Var5));
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        b = 1;
        arrayList = null;
        if (wb8Var != null) {
        }
        if (wb8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        j63 j63Var152 = j63Var6;
        l8 l8Var32 = new l8(ave.B8, j63Var152, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, g2i.o(-1, 8));
        mfc mfcVar32 = wb8Var.a.media;
        tLObject = mfcVar32.document;
        if (tLObject == null) {
        }
        tab tabVar2 = new tab(sb8Var.r, xb8Var.g2, tLObject, wb8Var.a, r22, arrayList2, j63Var152);
        tabVar2.setOnClickListener(new kx5(sb8Var, tabVar2, (byte) 21));
        tabVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(tabVar2, g2i.o(-1, -2));
    }

    @Override // i9
    public final void l() {
        if (!this.c && !this.w[0]) {
            pm.h3(new jb8(this, (byte) 3));
        }
        xb8 xb8Var = this.x;
        xb8Var.X0 = null;
        xb8Var.W0 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        wb8 wb8Var;
        boolean z2 = this.f;
        xb8 xb8Var = this.x;
        if (!z2 || ((wb8Var = xb8Var.s1) != null && wb8Var.b != null)) {
            xb8Var.g3 = null;
            xb8Var.h3 = null;
            return;
        }
        Context context = xb8Var.getContext();
        no8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final oj3 oj3Var = new oj3(this, actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 26);
        final byte b = 0;
        oh2 oh2Var = new oh2((byte) 0, false);
        c8[] c8VarArr = new c8[5];
        oh2Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        oh2Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, rf6.M0(2131753710, null), false, null);
        c.setOnClickListener(new u80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View c6Var = new c6(context, (byte) 10);
        c6Var.setMinimumWidth(pm.M(196.0f));
        c6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(c6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c6Var.getLayoutParams();
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(8.0f);
        c6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        oh2Var.c = x7Var;
        x7Var.setMinimumWidth(pm.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new z82(oj3Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, g2i.o(-1, 44));
        View c6Var2 = new c6(context, (byte) 11);
        c6Var2.setMinimumWidth(pm.M(196.0f));
        c6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(c6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) c6Var2.getLayoutParams();
        if (rf6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = pm.M(8.0f);
        c6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, rf6.M0(2131744681, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                oj3 oj3Var2 = oj3Var;
                switch (b3) {
                    case 0:
                        oj3Var2.p(true, true, 0.2f);
                        break;
                    case 1:
                        oj3Var2.p(true, true, 0.5f);
                        break;
                    case 2:
                        oj3Var2.p(true, true, 1.0f);
                        break;
                    case 3:
                        oj3Var2.p(true, true, 1.5f);
                        break;
                    default:
                        oj3Var2.p(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, rf6.M0(2131744684, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                oj3 oj3Var2 = oj3Var;
                switch (b32) {
                    case 0:
                        oj3Var2.p(true, true, 0.2f);
                        break;
                    case 1:
                        oj3Var2.p(true, true, 0.5f);
                        break;
                    case 2:
                        oj3Var2.p(true, true, 1.0f);
                        break;
                    case 3:
                        oj3Var2.p(true, true, 1.5f);
                        break;
                    default:
                        oj3Var2.p(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, rf6.M0(2131744685, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                oj3 oj3Var2 = oj3Var;
                switch (b32) {
                    case 0:
                        oj3Var2.p(true, true, 0.2f);
                        break;
                    case 1:
                        oj3Var2.p(true, true, 0.5f);
                        break;
                    case 2:
                        oj3Var2.p(true, true, 1.0f);
                        break;
                    case 3:
                        oj3Var2.p(true, true, 1.5f);
                        break;
                    default:
                        oj3Var2.p(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, rf6.M0(2131744688, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                oj3 oj3Var2 = oj3Var;
                switch (b32) {
                    case 0:
                        oj3Var2.p(true, true, 0.2f);
                        break;
                    case 1:
                        oj3Var2.p(true, true, 0.5f);
                        break;
                    case 2:
                        oj3Var2.p(true, true, 1.0f);
                        break;
                    case 3:
                        oj3Var2.p(true, true, 1.5f);
                        break;
                    default:
                        oj3Var2.p(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, rf6.M0(2131744682, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                oj3 oj3Var2 = oj3Var;
                switch (b32) {
                    case 0:
                        oj3Var2.p(true, true, 0.2f);
                        break;
                    case 1:
                        oj3Var2.p(true, true, 0.5f);
                        break;
                    case 2:
                        oj3Var2.p(true, true, 1.0f);
                        break;
                    case 3:
                        oj3Var2.p(true, true, 1.5f);
                        break;
                    default:
                        oj3Var2.p(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        xb8Var.g3 = oh2Var;
        oh2Var.N(true, efb.E1);
        Context context2 = xb8Var.getContext();
        j63 j63Var = this.d;
        c8 c8Var = new c8(0, j63Var, context2, false, false);
        xb8Var.h3 = c8Var;
        c8Var.k(rf6.M0(2131744689, null), R.drawable.msg_speed, null);
        xb8Var.a1(true);
        xb8Var.h3.setMinimumWidth(pm.M(196.0f));
        xb8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(xb8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) xb8Var.h3.getLayoutParams();
        if (rf6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = pm.M(48.0f);
        xb8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) xb8Var.g3.b);
        c8 c8Var2 = xb8Var.h3;
        c8Var2.T = new mb8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new nb8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(ave.B8, j63Var, xb8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, g2i.o(-1, 8));
        }
    }

    public final void u(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, e0d e0dVar) {
        iqb O0;
        xb8 xb8Var = this.x;
        if (!xb8Var.h1 || e0dVar == null || (e0dVar.media instanceof ngc) || (O0 = gg7.w1(xb8Var.g2).O0(Long.valueOf(-xb8Var.f1))) == null) {
            return;
        }
        lqb P0 = gg7.w1(xb8Var.g2).P0(O0.id);
        if (P0 == null) {
            P0 = wi7.c0(xb8Var.g2).J0(O0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (P0 == null || !P0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, rf6.M0(2131742951, null), false, this.d).setOnClickListener(new vh((Object) this, (Object) e0dVar, (Object) this.e, (Object) O0, (byte) 14));
    }
}
