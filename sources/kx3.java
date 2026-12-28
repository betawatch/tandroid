// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kx3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public kx3(ohe oheVar) {
        this.a = (byte) 1;
        this.c = oheVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        ki6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((ohe) this.c).k0 == null || ((String) this.b) == null || gm9.k0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((nx3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                ohe oheVar = (ohe) obj;
                ghb ghbVar = oheVar.m0;
                if (oheVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (oheVar.w() && oheVar.a()) {
                            if (!oheVar.B()) {
                                CharSequence q = oheVar.q();
                                if (q != null) {
                                    nm.g(q);
                                }
                            }
                            oheVar.t();
                            oheVar.e(true);
                            d0i d0iVar = oheVar.D;
                            if (d0iVar != null) {
                                d0iVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!oheVar.I() && (r = oheVar.r(oheVar.W, false)) != null) {
                            oheVar.u = 0;
                            oheVar.v = r.length();
                            oheVar.t();
                            oheVar.v();
                            nm.r(ghbVar);
                            nm.h3(ghbVar);
                        }
                    } else if (itemId == 3) {
                        if (oheVar.k0 != null) {
                            String language = ki6.D0().y.getLanguage();
                            iu iuVar = oheVar.k0;
                            CharSequence q2 = oheVar.q();
                            String str = (String) this.b;
                            ghb ghbVar2 = new ghb(this, (byte) 16);
                            l lVar = iuVar.a;
                            yye.N0(lVar.P, lVar.Q, str, language, q2, null, ghbVar2);
                        }
                        oheVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (oheVar.w()) {
                            jhe jheVar = oheVar.W;
                            xa7 messageObject = jheVar instanceof od2 ? ((od2) jheVar).getMessageObject() : null;
                            if (messageObject != null && oheVar.q() != null) {
                                oheVar.H(oheVar.u, oheVar.v, messageObject);
                                oheVar.e(true);
                            }
                        }
                        oheVar.t();
                    } else if (itemId == 16908320) {
                        oheVar.C();
                        oheVar.t();
                    } else if (itemId == 16908322) {
                        oheVar.G();
                        oheVar.t();
                    } else {
                        oheVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((nx3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, ki6.M0(2131746004, null));
                menu.add(0, 3, 2, ki6.M0(2131743405, null));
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
                ((nx3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        ohe oheVar;
        jhe jheVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((ohe) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((ohe) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (jheVar = (oheVar = (ohe) this.c).W) != null) {
                    CharSequence r = oheVar.r(jheVar, false);
                    if (!((ohe) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((ohe) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        ohe oheVar2 = (ohe) this.c;
                        if (oheVar2.Z || (oheVar2.u <= 0 && oheVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((ohe) this.c) instanceof aq9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    ohe oheVar3 = (ohe) this.c;
                    if (oheVar3 instanceof aq9) {
                        try {
                            nhe nheVar = oheVar3.C;
                            context = nheVar != null ? nheVar.getContext() : a.b;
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
                ohe oheVar4 = (ohe) this.c;
                if (oheVar4.k0 == null || oheVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    eqh.b(((ohe) this.c).q().toString(), new ahe(this, menu), new ahe(this, menu), false);
                }
                return true;
        }
    }

    public kx3(nx3 nx3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = nx3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
