// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cw3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public cw3(fub fubVar) {
        this.a = (byte) 1;
        this.c = fubVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        fg6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((fub) this.c).k0 == null || ((String) this.b) == null || gl9.c0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((fw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                fub fubVar = (fub) obj;
                rcb rcbVar = fubVar.m0;
                if (fubVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (fubVar.w() && fubVar.a()) {
                            if (!fubVar.B()) {
                                CharSequence q = fubVar.q();
                                if (q != null) {
                                    ul.g(q);
                                }
                            }
                            fubVar.t();
                            fubVar.e(true);
                            t8f t8fVar = fubVar.D;
                            if (t8fVar != null) {
                                t8fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!fubVar.I() && (r = fubVar.r(fubVar.W, false)) != null) {
                            fubVar.u = 0;
                            fubVar.v = r.length();
                            fubVar.t();
                            fubVar.v();
                            ul.r(rcbVar);
                            ul.e3(rcbVar);
                        }
                    } else if (itemId == 3) {
                        if (fubVar.k0 != null) {
                            String language = fg6.D0().y.getLanguage();
                            pt ptVar = fubVar.k0;
                            CharSequence q2 = fubVar.q();
                            String str = (String) this.b;
                            rcb rcbVar2 = new rcb(this, (byte) 27);
                            o oVar = ptVar.a;
                            jbc.M0(oVar.M, oVar.N, str, language, q2, null, rcbVar2);
                        }
                        fubVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (fubVar.w()) {
                            aub aubVar = fubVar.W;
                            k97 messageObject = aubVar instanceof qd2 ? ((qd2) aubVar).getMessageObject() : null;
                            if (messageObject != null && fubVar.q() != null) {
                                fubVar.H(fubVar.u, fubVar.v, messageObject);
                                fubVar.e(true);
                            }
                        }
                        fubVar.t();
                    } else if (itemId == 16908320) {
                        fubVar.C();
                        fubVar.t();
                    } else if (itemId == 16908322) {
                        fubVar.G();
                        fubVar.t();
                    } else {
                        fubVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((fw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, fg6.M0(2131746115, null));
                menu.add(0, 3, 2, fg6.M0(2131743553, null));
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
                ((fw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        fub fubVar;
        aub aubVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((fub) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((fub) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (aubVar = (fubVar = (fub) this.c).W) != null) {
                    CharSequence r = fubVar.r(aubVar, false);
                    if (!((fub) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((fub) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        fub fubVar2 = (fub) this.c;
                        if (fubVar2.Z || (fubVar2.u <= 0 && fubVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((fub) this.c) instanceof cp9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    fub fubVar3 = (fub) this.c;
                    if (fubVar3 instanceof cp9) {
                        try {
                            eub eubVar = fubVar3.C;
                            context = eubVar != null ? eubVar.getContext() : a.b;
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
                fub fubVar4 = (fub) this.c;
                if (fubVar4.k0 == null || fubVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    e0f.b(((fub) this.c).q().toString(), new rtb(this, menu), new rtb(this, menu), false);
                }
                return true;
        }
    }

    public cw3(fw3 fw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = fw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
