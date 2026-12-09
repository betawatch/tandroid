// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gw3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public gw3(bvb bvbVar) {
        this.a = (byte) 1;
        this.c = bvbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        kh6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((bvb) this.c).k0 == null || ((String) this.b) == null || am9.c0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((jw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                bvb bvbVar = (bvb) obj;
                psb psbVar = bvbVar.m0;
                if (bvbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (bvbVar.w() && bvbVar.a()) {
                            if (!bvbVar.B()) {
                                CharSequence q = bvbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            bvbVar.t();
                            bvbVar.e(true);
                            q9f q9fVar = bvbVar.D;
                            if (q9fVar != null) {
                                q9fVar.b();
                            }
                        }
                    } else if (itemId != 16908319) {
                        byte b2 = 3;
                        if (itemId == 3) {
                            if (bvbVar.k0 != null) {
                                String language = kh6.D0().y.getLanguage();
                                vt vtVar = bvbVar.k0;
                                CharSequence q2 = bvbVar.q();
                                String str = (String) this.b;
                                psb psbVar2 = new psb(this, b2);
                                o oVar = vtVar.a;
                                dcc.M0(oVar.M, oVar.N, str, language, q2, null, psbVar2);
                            }
                            bvbVar.t();
                        } else if (itemId == R.id.menu_quote) {
                            if (bvbVar.w()) {
                                wub wubVar = bvbVar.W;
                                pa7 messageObject = wubVar instanceof vd2 ? ((vd2) wubVar).getMessageObject() : null;
                                if (messageObject != null && bvbVar.q() != null) {
                                    bvbVar.H(bvbVar.u, bvbVar.v, messageObject);
                                    bvbVar.e(true);
                                }
                            }
                            bvbVar.t();
                        } else if (itemId == 16908320) {
                            bvbVar.C();
                            bvbVar.t();
                        } else if (itemId == 16908322) {
                            bvbVar.G();
                            bvbVar.t();
                        } else {
                            bvbVar.e(false);
                        }
                    } else if (!bvbVar.I() && (r = bvbVar.r(bvbVar.W, false)) != null) {
                        bvbVar.u = 0;
                        bvbVar.v = r.length();
                        bvbVar.t();
                        bvbVar.v();
                        bm.r(psbVar);
                        bm.f3(psbVar);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((jw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, kh6.M0(2131746106, null));
                menu.add(0, 3, 2, kh6.M0(2131743544, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((jw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        bvb bvbVar;
        wub wubVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((bvb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((bvb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (wubVar = (bvbVar = (bvb) this.c).W) != null) {
                    CharSequence r = bvbVar.r(wubVar, false);
                    if (!((bvb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((bvb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        bvb bvbVar2 = (bvb) this.c;
                        if (bvbVar2.Z || (bvbVar2.u <= 0 && bvbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((bvb) this.c) instanceof xp9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    bvb bvbVar3 = (bvb) this.c;
                    if (bvbVar3 instanceof xp9) {
                        try {
                            avb avbVar = bvbVar3.C;
                            context = avbVar != null ? avbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                bvb bvbVar4 = (bvb) this.c;
                if (bvbVar4.k0 == null || bvbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    z0f.b(((bvb) this.c).q().toString(), new nub(this, menu), new nub(this, menu), false);
                }
                return true;
        }
    }

    public gw3(jw3 jw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = jw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
