// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k04 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public k04(tod todVar) {
        this.a = (byte) 1;
        this.c = todVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        oo6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((tod) this.c).k0 == null || ((String) this.b) == null || nu9.k0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((n04) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                tod todVar = (tod) obj;
                ptb ptbVar = todVar.m0;
                if (todVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (todVar.w() && todVar.a()) {
                            if (!todVar.B()) {
                                CharSequence q = todVar.q();
                                if (q != null) {
                                    an.g(q);
                                }
                            }
                            todVar.t();
                            todVar.e(true);
                            r7h r7hVar = todVar.D;
                            if (r7hVar != null) {
                                r7hVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!todVar.I() && (r = todVar.r(todVar.W, false)) != null) {
                            todVar.u = 0;
                            todVar.v = r.length();
                            todVar.t();
                            todVar.v();
                            an.r(ptbVar);
                            an.h3(ptbVar);
                        }
                    } else if (itemId == 3) {
                        if (todVar.k0 != null) {
                            String language = oo6.D0().y.getLanguage();
                            wu wuVar = todVar.k0;
                            CharSequence q2 = todVar.q();
                            String str = (String) this.b;
                            ptb ptbVar2 = new ptb(this, (byte) 13);
                            o oVar = wuVar.a;
                            o6e.N0(oVar.P, oVar.Q, str, language, q2, null, ptbVar2);
                        }
                        todVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (todVar.w()) {
                            ood oodVar = todVar.W;
                            hh7 messageObject = oodVar instanceof vf2 ? ((vf2) oodVar).getMessageObject() : null;
                            if (messageObject != null && todVar.q() != null) {
                                todVar.H(todVar.u, todVar.v, messageObject);
                                todVar.e(true);
                            }
                        }
                        todVar.t();
                    } else if (itemId == 16908320) {
                        todVar.C();
                        todVar.t();
                    } else if (itemId == 16908322) {
                        todVar.G();
                        todVar.t();
                    } else {
                        todVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((n04) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, oo6.M0(2131746004, null));
                menu.add(0, 3, 2, oo6.M0(2131743405, null));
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
                ((n04) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        tod todVar;
        ood oodVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((tod) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((tod) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (oodVar = (todVar = (tod) this.c).W) != null) {
                    CharSequence r = todVar.r(oodVar, false);
                    if (!((tod) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((tod) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        tod todVar2 = (tod) this.c;
                        if (todVar2.Z || (todVar2.u <= 0 && todVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((tod) this.c) instanceof iy9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    tod todVar3 = (tod) this.c;
                    if (todVar3 instanceof iy9) {
                        try {
                            sod sodVar = todVar3.C;
                            context = sodVar != null ? sodVar.getContext() : a.b;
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
                tod todVar4 = (tod) this.c;
                if (todVar4.k0 == null || todVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    cyg.b(((tod) this.c).q().toString(), new fod(this, menu), new fod(this, menu), false);
                }
                return true;
        }
    }

    public k04(n04 n04Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = n04Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
