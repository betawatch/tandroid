// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ta1 implements j16, Serializable {
    public static final Object NO_RECEIVER = sa1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient j16 reflected;
    private final String signature;

    public ta1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // j16
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // j16
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public j16 compute() {
        j16 j16Var = this.reflected;
        if (j16Var != null) {
            return j16Var;
        }
        j16 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public j16 computeReflected() {
        hf9.a.getClass();
        return this;
    }

    @Override // i16
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public k16 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return hf9.a(cls);
        }
        hf9.a.getClass();
        return new u08(cls);
    }

    @Override // j16
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract j16 getReflected();

    @Override // j16
    public o16 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // j16
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // j16
    public p16 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // j16
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // j16
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // j16
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
